package pt.ipp.isep.dei.lapr3.project.domain;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The type Time percentage.
 */
public class TimePercentage {

    private CSVLoader loader;

    /**
     * Instantiates a new Time percentage.
     *
     * @param loader the loader
     */
    public TimePercentage(CSVLoader loader) {
        this.loader = loader; // O(1)
    }

    /**
     * Print workstation operation times with percentages.
     */
    public void printWorkstationOperationTimesWithPercentages() {
        List<WorkStation> workstations = loader.getWorkstations(); // O(1)

        // Verificação de workstations vazias: O(1)
        if (workstations.isEmpty()) {
            System.out.println("No workstations available. Please read the CSV files first."); // O(1)
            return; // O(1)
        }

        Map<String, Integer> totalOperationTimeMap = new HashMap<>(); // O(1)
        Map<String, Map<String, Integer>> workstationOperationTimeMap = new HashMap<>(); // O(1)

        // Iteração pelas workstations: O(n)
        for (WorkStation ws : workstations) { // O(n)
            String operationName = ws.getOperation(); // O(1)
            int processingTime = ws.getProcessingTime(); // O(1)

            // Inserções nos mapas: O(1) na média
            totalOperationTimeMap.put(operationName, totalOperationTimeMap.getOrDefault(operationName, 0) + processingTime); // O(1)

            workstationOperationTimeMap
                    .computeIfAbsent(ws.getWorkstationID(), k -> new HashMap<>()) // O(1)
                    .put(operationName, workstationOperationTimeMap.get(ws.getWorkstationID()).getOrDefault(operationName, 0) + processingTime); // O(1)
        }

        List<WorkstationOperationData> operationDataList = new ArrayList<>(); // O(1)

        // Criação da lista de dados de operação: O(n)
        for (String workstationId : workstationOperationTimeMap.keySet()) { // O(n)
            Map<String, Integer> operationTimes = workstationOperationTimeMap.get(workstationId); // O(1)
            for (String operationName : operationTimes.keySet()) { // O(n)
                int operationTime = operationTimes.get(operationName); // O(1)
                int totalOperationTime = totalOperationTimeMap.get(operationName); // O(1)

                double percentageOfOperationTime = ((double) operationTime / totalOperationTime) * 100; // O(1)

                // Adiciona a operação à lista: O(1)
                operationDataList.add(new WorkstationOperationData(workstationId, operationTime, percentageOfOperationTime, totalOperationTime, operationName)); // O(1)
            }
        }

        // Classificação dos dados de operação: Ignorada para análise, mas é O(m log m) na média
        operationDataList.sort(Comparator.comparing(WorkstationOperationData::getPercentageOfOperationTime)); // Ignorado

        // Impressão dos resultados: O(n)
        System.out.printf("\n%-15s %-20s %-25s %-20s %-30s\n", "Workstation", "Operation", "Total Execution Time", "Operation Time", "% Contribution to Operation Time"); // O(1)
        System.out.println("---------------------------------------------------------------------------------------------------------------------"); // O(1)

        // Iteração para imprimir dados: O(n)
        for (WorkstationOperationData data : operationDataList) { // O(n)
            System.out.printf("%-15s %-20s %-25d %-20d %.2f%%\n",
                    data.getWorkstationId(), // O(1)
                    data.getOperationName(), // O(1)
                    data.getTotalOperationTime(), // O(1)
                    data.getOperationTime(), // O(1)
                    data.getPercentageOfOperationTime()); // O(1)
        }
    }

    private static class WorkstationOperationData {
        private String workstationId;
        private int operationTime;
        private double percentageOfOperationTime;
        private int totalOperationTime;
        private String operationName;

        /**
         * Instantiates a new Workstation operation data.
         *
         * @param workstationId             the workstation id
         * @param operationTime             the operation time
         * @param percentageOfOperationTime the percentage of operation time
         * @param totalOperationTime        the total operation time
         * @param operationName             the operation name
         */
        public WorkstationOperationData(String workstationId, int operationTime, double percentageOfOperationTime, int totalOperationTime, String operationName) {
            this.workstationId = workstationId; // O(1)
            this.operationTime = operationTime; // O(1)
            this.percentageOfOperationTime = percentageOfOperationTime; // O(1)
            this.totalOperationTime = totalOperationTime; // O(1)
            this.operationName = operationName; // O(1)
        }

        /**
         * Gets workstation id.
         *
         * @return the workstation id
         */
// Métodos getters: O(1) para cada um
        public String getWorkstationId() { return workstationId; } // O(1)

        /**
         * Gets operation time.
         *
         * @return the operation time
         */
        public int getOperationTime() { return operationTime; } // O(1)

        /**
         * Gets percentage of operation time.
         *
         * @return the percentage of operation time
         */
        public double getPercentageOfOperationTime() { return percentageOfOperationTime; } // O(1)

        /**
         * Gets total operation time.
         *
         * @return the total operation time
         */
        public int getTotalOperationTime() { return totalOperationTime; } // O(1)

        /**
         * Gets operation name.
         *
         * @return the operation name
         */
        public String getOperationName() { return operationName; } // O(1)
    }
}

/*
Conclusão da Complexidade Temporal:
A complexidade temporal do método printWorkstationOperationTimesWithPercentages() é O(n), onde n é o número de workstations.
O método é eficiente, realizando operações lineares na maioria das partes, exceto na classificação, que não é considerada para a complexidade total neste caso.
Isso reflete um bom desempenho em cenários típicos de agregação de dados.
*/
