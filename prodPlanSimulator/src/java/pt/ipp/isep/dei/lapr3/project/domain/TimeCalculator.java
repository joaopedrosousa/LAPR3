package pt.ipp.isep.dei.lapr3.project.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The type Time calculator.
 */
public class TimeCalculator {

    private List<WorkStation> workStations;

    /**
     * Instantiates a new Time calculator.
     *
     * @param workStations the work stations
     */
    public TimeCalculator(List<WorkStation> workStations) {
        this.workStations = workStations; // O(1)
    }

    /**
     * Print total operation times.
     */
    public void printTotalOperationTimes() {
        // Verificação inicial: O(1)
        if (workStations == null || workStations.isEmpty()) {
            System.out.println("No workstations available. Please read the CSV files first."); // O(1)
            return; // O(1)
        }

        Map<String, Integer> operationTimeMap = new HashMap<>(); // O(1)

        // Construção do mapa operationTimeMap: O(n)
        for (WorkStation ws : workStations) { // O(n)
            String operationName = ws.getOperation(); // O(1)
            int time = ws.getProcessingTime(); // O(1)

            // Operações no mapa: O(1) na média
            operationTimeMap.put(operationName, operationTimeMap.getOrDefault(operationName, 0) + time); // O(1)
        }

        // Impressão dos resultados: O(m) onde m <= n
        for (Map.Entry<String, Integer> entry : operationTimeMap.entrySet()) { // O(m) que é O(n) no pior caso
            String operation = entry.getKey(); // O(1)
            int totalTime = entry.getValue(); // O(1)
            // O(1)
            System.out.println("The total time for operation '" + operation + "' is " + totalTime + " units of time."); // O(1)
        }
    }
}

/*
Conclusão da Complexidade Temporal:
A complexidade temporal do método printTotalOperationTimes() é O(n), onde n é o número de workstations.
Isso indica que o desempenho do método é linear em relação ao número de workstations, o que é eficiente para tarefas de agregação como a soma de tempos de operação.
*/
