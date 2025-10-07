package pt.ipp.isep.dei.lapr3.project.domain;

import pt.ipp.isep.dei.lapr3.project.ui.console.utils.Priority;

import java.util.*;
import java.util.stream.Collectors;
import java.util.Map.Entry;

import static javax.swing.UIManager.get;

/**
 * The type Simulator.
 */
public class Simulator {
    private List<Article> items;
    private List<WorkStation> workStations;
    private Map<String, Queue<Article>> operationQueues;
    private Map<String, List<WorkStation>> operationWorkStations;
    private int globalTime;
    private boolean usePriority;
    private StringBuilder simulationLog;

    private Map<String, List<Integer>> executionTimesPerOperation;
    private Map<String, List<Integer>> waitingTimesPerOperation;
    private Map<String, Map<String, Integer>> flowDependencies;

    private ProductionTree productionTree;

    /**
     * Instantiates a new Simulator.
     *
     * @param items        the items
     * @param workStations the work stations
     * @param usePriority  whether to use priority ordering in queues
     * @throws IllegalArgumentException if items or workStations are null or empty
     */
    public Simulator(List<Article> items, List<WorkStation> workStations, boolean usePriority) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Article list is null.");
        }

        this.items = items;
        this.workStations = workStations;
        this.operationQueues = new HashMap<>();
        this.operationWorkStations = new HashMap<>();
        this.globalTime = 0;
        this.usePriority = usePriority;

        this.executionTimesPerOperation = new HashMap<>();
        this.waitingTimesPerOperation = new HashMap<>();
        this.flowDependencies = new HashMap<>();

        this.simulationLog = new StringBuilder();
        this.productionTree = null;

        setupWorkStations();  // O(W log W), onde W é o número de workstations
        setupQueues();        // O(M), onde M é o número de artigos
    }

    private void setupWorkStations() {
        Collections.sort(workStations);  // O(W log W), onde W é o número de workstations
        for (WorkStation ws : workStations) {
            String operation = ws.getOperation();
            operationWorkStations.computeIfAbsent(operation, k -> new ArrayList<>()).add(ws);
        }
        if (operationWorkStations.isEmpty()) {
            throw new IllegalArgumentException("No operations were mapped to workstations. Check workstation configurations.");
        }
    }

    private void setupQueues() {
        for (Article article : items) {
            String operation = article.getNextOperation();
            if (operation != null) {
                operationQueues.computeIfAbsent(operation, k -> new LinkedList<>()).add(article);
                article.setArrivalTime(globalTime);

                List<WorkStation> stations = operationWorkStations.get(operation);
                if (stations == null || stations.isEmpty()) {
                    throw new IllegalArgumentException("Article " + article.getId() + " requires operation '" + operation + "', but no workstations are available to perform this operation.");
                }
            }
        }
    }

    /**
     * Checks if all queues are empty.
     *
     * @return true if all queues are empty, false otherwise.
     */
    public boolean areAllQueuesEmpty() {
        return operationQueues.values().stream().allMatch(Queue::isEmpty);  // O(N), onde N é o número total de filas
    }

    /**
     * Runs the simulation.
     *
     * @return true if the simulation runs successfully, false otherwise.
     */
    public boolean runSimulation() {
        boolean itemsProcessed;
        boolean simulationSuccessful = true;

        try {
            do {
                itemsProcessed = false;
                int earliestAvailableTime = Integer.MAX_VALUE;  // Guarda o próximo tempo de disponibilidade mais próximo

                List<Article> articlesToMove = new ArrayList<>();  // Armazena artigos prontos para mover para a próxima operação

                // Loop sobre as chaves únicas dos tipos de operações
                for (String operation : new HashSet<>(operationQueues.keySet())) {  // O(N), onde N é o número de operações
                    Queue<Article> queue = operationQueues.get(operation);

                    if (queue == null) {
                        throw new IllegalArgumentException("Operation queue '" + operation + "' was not initialized.");
                    }

                    if (!queue.isEmpty()) {
                        List<Article> sortedQueue = new ArrayList<>(queue);
                        if (usePriority) {
                            // Ordenação baseada em prioridade
                            sortedQueue.sort(Comparator.comparing(Article::getPriority).reversed());  // O(M log M), onde M é o tamanho da fila
                        }

                        List<WorkStation> stations = operationWorkStations.get(operation);

                        if (stations == null || stations.isEmpty()) {
                            throw new IllegalStateException("No workstations available for operation: " + operation);
                        }

                        // Processamento dos artigos em cada estação de trabalho
                        for (WorkStation ws : stations) {  // O(S), onde S é o número de estações para cada operação
                            if (!sortedQueue.isEmpty() && ws.isAvailable(globalTime)) {
                                Article article = sortedQueue.remove(0);
                                queue.remove(article);

                                // Waiting time calculation
                                int waitingTime = globalTime - article.getArrivalTime();
                                addWaitingTime(operation, waitingTime);

                                // Article processing on the workstation
                                ws.processArticle(globalTime);

                                if (article.getProcessedTime() == 0) {
                                    article.setProcessedTime(globalTime);
                                }

                                String message = "Processing article " + article.getId() + " on workstation " + ws.getWorkstationID() +
                                        " for operation " + operation + " at time " + article.getProcessedTime() + ", taking " + ws.getProcessingTime() + " units of time.";
                                simulationLog.append(message).append("\n");

                                article.setProcessedTime(ws.getProcessingTime());

                                itemsProcessed = true;

                                // Runtime recording
                                addExecutionTime(operation, ws.getProcessingTime());

                                // Moves the article to the next operation
                                article.moveToNextOperation();
                                String nextOperation = article.getNextOperation();
                                if (nextOperation != null) {
                                    articlesToMove.add(article);
                                    article.setArrivalTime(globalTime + ws.getProcessingTime());  // Definindo o tempo de chegada para a próxima operação
                                    String moveMessage = "Article " + article.getId() + " is being moved to the next operation: " + nextOperation;
                                    simulationLog.append(moveMessage).append("\n");

                                    // Update flow dependencies
                                    List<WorkStation> nextStations = operationWorkStations.get(nextOperation);
                                    if (nextStations != null && !nextStations.isEmpty()) {
                                        String currentStation = ws.getWorkstationID();
                                        String nextStation = nextStations.get(0).getWorkstationID();
                                        updateFlowDependencies(currentStation, nextStation);
                                    }
                                } else {
                                    simulationLog.append("Article " + article.getId() + " has completed all operations.\n");
                                }
                            } else if (ws.getAvailableAt() < earliestAvailableTime) {
                                // Saves the next closest available time to advance globalTime correctly
                                earliestAvailableTime = ws.getAvailableAt();
                            }
                        }
                    }
                }

                // Move the articles for the next queue for the operation
                for (Article article : articlesToMove) {  // O(M), onde M é o número de artigos a serem movidos
                    String nextOperation = article.getNextOperation();
                    if (nextOperation != null) {
                        operationQueues.computeIfAbsent(nextOperation, k -> new LinkedList<>()).add(article);  // O(1)
                    }
                }

                // Updates globalTime to the next available time, or increments by 1 if processing has taken place
                globalTime = itemsProcessed ? globalTime + 1 : earliestAvailableTime;

            } while (itemsProcessed || !areAllQueuesEmpty());  // O(T), onde T é o número de iterações da simulação

        } catch (Exception e) {
            simulationSuccessful = false;
        }

        return simulationSuccessful;  // O(1)
    }

    /**
     * Calculate average time double.
     *
     * @param totalExecutionTime the total execution time
     * @param totalWaitingTime   the total waiting time
     * @param numberOfOperations the number of operations
     * @return the double
     */
    public double calculateAverageTime(double totalExecutionTime, double totalWaitingTime, int numberOfOperations) {
        return (totalExecutionTime + totalWaitingTime) / numberOfOperations;
    }

    private void addExecutionTime(String operation, int executionTime) {
        executionTimesPerOperation.computeIfAbsent(operation, k -> new ArrayList<>()).add(executionTime);  // O(1)
    }

    private void addWaitingTime(String operation, int waitingTime) {
        waitingTimesPerOperation.computeIfAbsent(operation, k -> new ArrayList<>()).add(waitingTime);  // O(1)
    }

    private void updateFlowDependencies(String currentStation, String nextStation) {
        Map<String, Integer> transitions = flowDependencies.computeIfAbsent(currentStation, k -> new HashMap<>());
        transitions.put(nextStation, transitions.getOrDefault(nextStation, 0) + 1);  // O(1)
    }

    /**
     * Gets the average execution and waiting times for each operation.
     *
     * @return a map where the key is the operation and the value is an array with average execution and waiting times.
     */
    public Map<String, double[]> getAverageTimes() {

        Map<String, double[]> avgTimes = new HashMap<>();  // O(1)

        // Para cada operação, calcular o tempo médio de execução e espera
        for (String operation : executionTimesPerOperation.keySet()) {  // O(O), onde O é o número de operações
            List<Integer> executionTimes = executionTimesPerOperation.get(operation);  // O(1)
            List<Integer> waitingTimes = waitingTimesPerOperation.getOrDefault(operation, new ArrayList<>());  // O(1)

            double avgExecutionTime = executionTimes.stream().collect(Collectors.averagingInt(Integer::intValue));  // O(N), onde N é o número de tempos de execução
            double avgWaitingTime = waitingTimes.isEmpty() ? 0 : waitingTimes.stream().collect(Collectors.averagingInt(Integer::intValue));  // O(M), onde M é o número de tempos de espera

            avgTimes.put(operation, new double[]{avgExecutionTime, avgWaitingTime});  // O(1)
        }

        return avgTimes;  // O(1)
    }

    /**
     * Gets the flow dependencies between workstations.
     *
     * @return a map where the key is a workstation and the value is a list of transitions to other workstations.
     */
    public Map<String, List<Entry<String, Integer>>> getFlowDependencies() {

        Map<String, List<Entry<String, Integer>>> sortedDependencies = new HashMap<>();  // O(1)

        for (String station : flowDependencies.keySet()) {  // O(k), onde k é o número total de estações
            Map<String, Integer> transitions = flowDependencies.get(station);  // O(1)

            List<Entry<String, Integer>> sortedTransitions = transitions.entrySet().stream()
                    .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))  // O(m log m), onde m é o número de transições
                    .collect(Collectors.toList());  // O(m)

            sortedDependencies.put(station, sortedTransitions);  // O(1)
        }

        return sortedDependencies;  // O(1)
    }

    /**
     * Gets the total production time from all workstations.
     *
     * @return the total production time.
     */
    public int getTotalProductionTime() {
        return workStations.stream().mapToInt(WorkStation::getTotalProductionTime).sum();  // O(W), onde W é o número de workstations
    }

    /**
     * Gets simulation log.
     *
     * @return the simulation log
     */
    public String getSimulationLog() {
        return simulationLog.toString();  // O(1)
    }

    /**
     * Sets items.
     *
     * @param items the items
     */
    public void setItems(List<Article> items) {
        this.items = items;
    }

    /**
     * Gets items.
     *
     * @return the items
     */
    public List<Article> getItems() {
        return items;
    }

}
