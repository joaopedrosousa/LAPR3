package pt.ipp.isep.dei.lapr3.project.ui.console.menu;

import pt.ipp.isep.dei.lapr3.project.controller.GraphController;
import pt.ipp.isep.dei.lapr3.project.domain.Activity;
import pt.ipp.isep.dei.lapr3.project.domain.graph.map.MapGraph;
import pt.ipp.isep.dei.lapr3.project.ui.console.SimulateProjectDelaysUI;

import java.util.List;
import java.util.Scanner;

/**
 * The {@code GraphUI} class serves as the user interface for managing the graph creation and analysis process.
 */
public class GraphUI implements Runnable {
    private final GraphController controller;
    private boolean isGraphCreated; // Flag to track graph creation

    /**
     * Instantiates a new GraphUI.
     */
    public GraphUI() {
        controller = new GraphController();
        isGraphCreated = false;
    }

    private GraphController getController() {
        return this.controller;
    }

    @Override
    public void run() {
        System.out.println("\n****** Graph Management Menu ******\n");

        boolean exit = false;
        Scanner scanner = new Scanner(System.in);

        while (!exit) {
            StringBuilder menuBuilder = new StringBuilder();
            menuBuilder.append("\n╔═════════════════════════════════════════════════════════╗\n");
            menuBuilder.append("║                       MENU OPTIONS                      ║\n");
            menuBuilder.append("╠═════════════════════════════════════════════════════════╣\n");
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "1", "Create Graph"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "2", "Print graph"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "3", "Export Graph to Image"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "4", "Check Circular Dependencies"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "5", "Calculate Earliest and Latest Times"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "6", "Export Earliest and Latest Times"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "7", "Identify Bottlenecks"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "8", "Show Critical Paths"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "9", "Delay an Activity"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "10", "Topological Sort"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "0", "Return to Main Menu"));
            menuBuilder.append("╚═════════════════════════════════════════════════════════╝\n");

            System.out.println(menuBuilder.toString());
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Clear buffer
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                continue;
            }

            switch (choice) {
                case 1:
                    createGraph();
                    if (isGraphCreated) {
                        System.out.println("\nPERT-CPM GRAPH CREATED SUCCESSFULLY\n");
                    }
                    break;
                case 2:
                    printGraph();
                    break;
                case 3:
                    if (validateGraphCreated()) exportGraphToDOT();
                    break;
                case 4:
                    createGraph();
                    if (validateGraphCreated()) checkCircularDependencies();
                    break;
                case 5:
                    createGraph();
                    if (validateGraphCreated()) calculateTimes();
                    break;
                case 6:
                    if (validateGraphCreated()) exportGraphToCSV();
                    break;
                case 7:
                    createGraph();
                    if (validateGraphCreated()) identifyBottlenecks();
                    break;
                case 8:
                    createGraph();
                    if (validateGraphCreated()) showCriticalPaths();
                    break;
                case 9:
                    createGraph();
                    if (validateGraphCreated()) {
                        new SimulateProjectDelaysUI(getController()).run();
                    System.out.println("\nCritical paths updated.\n");
                    calculateTimes();
                    }
                    break;
                case 10:
                    createGraph();
                    if (validateGraphCreated()) performTopologicalSort();
                    break;
                case 0:
                    exit = true;
                    new ProductionManagerUI().run();
                    break;
                default:
                    System.out.println("Invalid option. Please try again.\n");
            }
        }
    }

    /**
     * Prints the graph
     */
    private void printGraph() {
        MapGraph<Activity, Double> updatedGraph = controller.buildGraph();
        System.out.println(updatedGraph);
    }

    /**
     * Verifies if the graph is created before executing graph-dependent options.
     */
    private boolean validateGraphCreated() {
        if (!isGraphCreated) {
            System.out.println("Error: Please create the graph first (Option 1).");
            return false;
        }
        return true;
    }

    /**
     * Handles the "Create Graph" menu option.
     */
    private void createGraph() {
        boolean smallOrLargeFile = chooseFile();
        getController().resetGraph();

        try {
            if (smallOrLargeFile) {
                getController().setupGraph("data.csv\\activities_small.csv");
            } else {
                getController().setupGraph("data.csv\\activities.csv");
            }
            MapGraph<Activity, Double> createdMap = getController().buildGraph();

            isGraphCreated = true; // Set flag to true
        } catch (Exception e) {
            System.out.println("Error creating graph: " + e.getMessage());
        }
    }

    private boolean chooseFile() {
        Scanner scanner = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.print("What file do you wish to use? (0 for small / 1 for large): ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                if (choice == 0) {
                    System.out.println("You chose the small file.");
                    return true; // true for small
                } else if (choice == 1) {
                    System.out.println("You chose the large file.");
                    return false; // false for large
                } else {
                    System.out.println("Invalid choice. Please enter 0 or 1.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number (0 or 1).");
                scanner.next();
            }
        }
    }

    private void exportGraphToDOT() {
        try {
            String fileName = "project_graph.dot";
            String imageName = "project_graph.png";
            getController().exportGraphToDOT(fileName, imageName);
            System.out.println("Graph exported successfully to DOT format.");
        } catch (Exception e) {
            System.out.println("Error exporting graph to DOT: " + e.getMessage());
        }
    }

    private void checkCircularDependencies() {
        try {
            MapGraph<Activity, Double> graph = getController().buildGraph();
            boolean hasCycle = getController().hasCircularDependency(graph);
            if (hasCycle) {
                System.out.println("Error: The graph contains circular dependencies, making it invalid.");
            } else {
                System.out.println("Success: The graph is valid with no circular dependencies.");
            }
        } catch (Exception e) {
            System.out.println("Error checking dependencies: " + e.getMessage());
        }
    }

    private void calculateTimes() {
        try {
            getController().calculateTimes();
            System.out.println("Earliest and latest times calculated successfully.");
        } catch (Exception e) {
            System.out.println("Error calculating times: " + e.getMessage());
        }
    }

    private void exportGraphToCSV() {
        try {
            String fileName = "schedule.csv";
            getController().exportSchedule(fileName);
            System.out.println("Graph schedule exported successfully to: " + fileName);
        } catch (Exception e) {
            System.out.println("Error exporting graph to CSV: " + e.getMessage());
        }
    }

    /**
     * Exibe o(s) caminho(s) crítico(s).
     */
    private void showCriticalPaths() {
        try {
            getController().identifyCriticalPath();
        } catch (Exception e) {
            System.out.println("Error identifying critical paths: " + e.getMessage());
        }
    }

    private void identifyBottlenecks() {
        try {
            getController().analyzeBottlenecks();
            System.out.println("Bottlenecks identified successfully.");
        } catch (Exception e) {
            System.out.println("Error identifying bottlenecks: " + e.getMessage());
        }
    }

    /**
     * Handles the "Perform Topological Sort" menu option.
     */
    private void performTopologicalSort() {
        try {
            List<Activity> sortedActivities = getController().performTopologicalSort();
            if (sortedActivities == null) {
                System.out.println("Error: The graph contains circular dependencies. Topological sorting is not possible.");
            } else {
                System.out.println("\nTopological Sort Result:");
                for (Activity activity : sortedActivities) {
                    System.out.println(" - Activity " + activity.getId() + " - " + activity.getDescription());
                }
            }
        } catch (Exception e) {
            System.out.println("Error performing topological sort: " + e.getMessage());
        }
    }

}
