package pt.ipp.isep.dei.lapr3.project.ui.console.menu;

import pt.ipp.isep.dei.lapr3.project.controller.SimulatorController;
import pt.ipp.isep.dei.lapr3.project.database.ProductionPlannerExporter;
import pt.ipp.isep.dei.lapr3.project.domain.CSVLoader;
import pt.ipp.isep.dei.lapr3.project.ui.console.*;
import pt.ipp.isep.dei.lapr3.project.ui.console.utils.Utils;

import java.util.Scanner;

/**
 * The type Production manager ui.
 */
public class ProductionManagerUI implements Runnable {

    private final CSVLoader loader;
    private final TimeCalculatorUI timeCalculatorUI;
    private final TimePercentageUI timePercentageUI;
    private boolean filesRead;

    /**
     * Instantiates a new ProductionManagerUI.
     */
    public ProductionManagerUI() {
        loader = new CSVLoader();
        timeCalculatorUI = new TimeCalculatorUI();
        timePercentageUI = new TimePercentageUI();
        filesRead = false;
    }

    @Override
    public void run() {
        System.out.println("\n****** Production Manager Menu ******\n");

        boolean exit = false;
        Scanner scanner = new Scanner(System.in);

        while (!exit) {
            StringBuilder menuBuilder = new StringBuilder();
            menuBuilder.append("\n╔═════════════════════════════════════════════════════════════════╗\n");
            menuBuilder.append("║                     PRODUCTION MANAGER MENU                     ║\n");
            menuBuilder.append("╠═════════════════════════════════════════════════════════════════╣\n");
            menuBuilder.append(String.format("║ %-2s │ %-58s ║%n", "1", "Read Files"));
            menuBuilder.append(String.format("║ %-2s │ %-58s ║%n", "2", "Start Simulator"));
            menuBuilder.append(String.format("║ %-2s │ %-58s ║%n", "3", "Calculate Execution Times by Operation"));
            menuBuilder.append(String.format("║ %-2s │ %-58s ║%n", "4", "List Workstations with Operation Times and Percentages"));
            menuBuilder.append(String.format("║ %-2s │ %-58s ║%n", "5", "Production Tree Management"));
            menuBuilder.append(String.format("║ %-2s │ %-58s ║%n", "6", "Graph Management"));
            menuBuilder.append(String.format("║ %-2s │ %-58s ║%n", "7", "Fulfill Orders"));
            menuBuilder.append(String.format("║ %-2s │ %-58s ║%n", "8", "Export production planner"));
            menuBuilder.append(String.format("║ %-2s │ %-58s ║%n", "0", "Exit"));
            menuBuilder.append("╚═════════════════════════════════════════════════════════════════╝\n");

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
                    readFiles();
                    break;
                case 2:
                    if (validateFilesRead()) new SimulatorUI().run();
                    break;
                case 3:
                    if (validateFilesRead()) timeCalculatorUI.run();
                    break;
                case 4:
                    if (validateFilesRead()) timePercentageUI.run();
                    break;
                case 5:
                    if (validateFilesRead()) new TreeUI().run();
                    break;
                case 6:
                    if (validateFilesRead()) new GraphUI().run();
                    break;
                case 7:
                    if (validateFilesRead()) {
                        new OrderSimulatorUI().run();
                    }
                    break;
                case 8:
                    if (validateFilesRead()) new ProductionPlannerExporter().main();
                    break;
                case 0:
                    exit = true;
                    new MainMenuUI().run();
                    break;
                default:
                    System.out.println("Invalid option. Please try again.\n");
            }
        }

        scanner.close();
    }

    /**
     * Reads the CSV files and prepares the environment.
     */
    private void readFiles() {
        try {
            loader.mapArticles("data.csv\\articles.csv");
            loader.mapWorkstations("data.csv\\workstations.csv");
            filesRead = true;
            System.out.println("CSV files have been read successfully.");
            timeCalculatorUI.setWorkstations(loader.getWorkstations());
            timePercentageUI.setLoader(loader);
        } catch (Exception e) {
            System.out.println("Error reading files: " + e.getMessage());
        }
    }

    /**
     * Validates if files have been read before proceeding.
     */
    private boolean validateFilesRead() {
        if (!filesRead) {
            System.out.println("Please read the CSV files first.");
            return false;
        }
        return true;
    }
}
