package pt.ipp.isep.dei.lapr3.project.ui.console.menu;

import pt.ipp.isep.dei.lapr3.project.database.ExportData;

import java.util.Scanner;

/**
 * The type Product owner ui.
 */
public class ProductOwnerUI implements Runnable {

    /**
     * Instantiates a new ProductOwner UI.
     */
    public ProductOwnerUI() {
    }

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);
        boolean keepRunning = true;

        while (keepRunning) {
            System.out.println("\n=== Product Owner Menu ===");
            System.out.println("1. Export Items to CSV");
            System.out.println("2. Export Operations to CSV");
            System.out.println("3. Export Bill of Operations (BOO) to CSV");
            System.out.println("0. Exit");
            System.out.print("Please select an option: ");

            String option = scanner.nextLine().trim();

            switch (option) {
                case "1" -> {
                    System.out.println("\nExporting Items...");
                    ExportData.exportItemsToCSV();
                }
                case "2" -> {
                    System.out.println("\nExporting Operations...");
                    ExportData.exportOperationsToCSV();
                }
                case "3" -> {
                    System.out.println("\nExporting Bill of Operations (BOO)...");
                    ExportData.exportBooToCSV();
                }
                case "0" -> {
                    keepRunning = false;
                    System.out.println("Exiting...");
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }

        new MainMenuUI().run();
    }
}
