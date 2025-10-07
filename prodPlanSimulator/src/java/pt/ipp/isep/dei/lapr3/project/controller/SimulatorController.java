package pt.ipp.isep.dei.lapr3.project.controller;

import pt.ipp.isep.dei.lapr3.project.domain.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.LongAdder;
import java.util.stream.Collectors;

/**
 * The type Simulator controller.
 */
public class SimulatorController {
    private Simulator simulator;
    private StringBuilder outputLog;

    /**
     * Instantiates a new Simulator controller.
     */
    public SimulatorController() {
        this.outputLog = new StringBuilder();
    }


    private void setupSimulator(boolean usePriority, boolean addNewItems) {
        CSVLoader loader = new CSVLoader();
        loader.mapWorkstations("data.csv\\workstations.csv");
        loader.mapBOO("data.csv\\boo_v2.csv");
        loader.mapItems("data.csv\\items1.csv");
        loader.mapOperations("data.csv\\operations.csv");

        List<WorkStation> workStations = loader.getWorkstations();

        loader.mapArticles("data.csv\\articles.csv");
        if (addNewItems) {
            loader.addNewItemsToSimulator();
        }

        List<Article> articles = loader.getArticles();

        if (articles == null || articles.isEmpty()) {
            throw new IllegalArgumentException("No articles loaded. Please check 'articles.csv'.");
        }
        if (workStations == null || workStations.isEmpty()) {
            throw new IllegalArgumentException("No workstations loaded. Please check 'workstations.csv'.");
        }

        simulator = new Simulator(articles, workStations, usePriority);
    }


    /**
     * Start simulator boolean.
     *
     * @param usePriority the use priority
     * @param addNewItems the add new items
     * @return the boolean
     */
    public boolean startSimulator(boolean usePriority, boolean addNewItems) {
        try {
            setupSimulator(usePriority, addNewItems);
            boolean simulationSuccess = simulator.runSimulation();

            if (simulationSuccess) {
                outputLog.append(simulator.getSimulationLog()).append("\n");

                Map<String, double[]> avgTimes = simulator.getAverageTimes();
                outputLog.append(String.format("\n%-15s | %-20s | %-20s%n", "Operation", "Avg Execution Time", "Avg Waiting Time"))
                        .append("---------------------------------------------------------------\n");

                for (String operation : avgTimes.keySet()) {
                    double[] times = avgTimes.get(operation);
                    outputLog.append(String.format("%-15s | %-20.2f | %-20.2f%n", operation, times[0], times[1]));
                }

                Map<String, List<Entry<String, Integer>>> dependencies = simulator.getFlowDependencies();
                outputLog.append("\nFlow Dependencies between WorkStations:\n");
                for (String station : dependencies.keySet()) {
                    List<Entry<String, Integer>> transitions = dependencies.get(station);
                    String transitionsString = transitions.stream()
                            .map(e -> "(" + e.getKey() + "," + e.getValue() + ")")
                            .collect(Collectors.joining(","));
                    outputLog.append(station).append(" : [").append(transitionsString).append("]\n");
                }
            }

            return simulationSuccess;
        } catch (IllegalArgumentException e) {
            outputLog.append(e.getMessage()).append("\n");
            return false;
        }
    }

    /**
     * Sets up the simulator using items loaded from orders.csv.
     *
     * @param usePriority whether to prioritize items during simulation.
     */
    public void setupSimulatorForOrderItems(boolean usePriority) {
        try {
            CSVLoader loader = new CSVLoader();
            loader.mapWorkstations("data.csv\\workstation_operations.csv");
            loader.mapArticles("data.csv\\orders_items.csv");
            List<Article> orderItems = loader.mapOrderItems("data.csv\\orders.csv", "data.csv\\orders_items.csv"); // Mapeia artigos específicos das ordens

            List<WorkStation> workStations = loader.getWorkstations();

            if (workStations == null || workStations.isEmpty()) {
                throw new IllegalArgumentException("No workstations loaded. Please check 'workstation_operations.csv'.");
            }

            if (orderItems == null || orderItems.isEmpty()) {
                throw new IllegalArgumentException("No valid items found in 'orders.csv'.");
            }

            simulator = new Simulator(orderItems, workStations, usePriority);

        } catch (IllegalArgumentException e) {
            outputLog.append("⚠️ Error during simulator setup: ").append(e.getMessage()).append("\n");
            throw e;
        } catch (Exception e) {
            outputLog.append("⚠️ Unexpected Error during simulator setup: ").append(e.getMessage()).append("\n");
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }


    /**
     * Starts the simulator using items loaded from orders.csv.
     *
     * @param usePriority whether to prioritize items during simulation.
     * @return true if the simulation was successful, false otherwise.
     */
    public boolean startSimulatorForOrderItems(boolean usePriority) {
        try {
            setupSimulatorForOrderItems(usePriority);
            boolean simulationSuccess = simulator.runSimulation();

            if (simulationSuccess) {
                outputLog.append(simulator.getSimulationLog()).append("\n");
                outputLog.append("✅ All orders have been successfully fulfilled.\n");
            } else {
                outputLog.append("❌ Simulation failed while processing orders.\n");
            }
            return simulationSuccess;

        } catch (IllegalArgumentException e) {
            outputLog.append("⚠️ Error: ").append(e.getMessage()).append("\n");
            return false;
        } catch (Exception e) {
            outputLog.append("⚠️ Unexpected Error: ").append(e.getMessage()).append("\n");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Gets output log.
     *
     * @return the output log
     */
    public String getOutputLog() {
        return outputLog.toString();
    }

    /**
     * Gets total production time.
     *
     * @return the total production time
     */
    public int getTotalProductionTime() {
        return simulator.getTotalProductionTime();
    }

    /**
     * Gets simulator.
     *
     * @return the simulator
     */
    public Simulator getSimulator() {
        return simulator;
    }

}

