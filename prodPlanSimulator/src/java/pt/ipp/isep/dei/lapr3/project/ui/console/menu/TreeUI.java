package pt.ipp.isep.dei.lapr3.project.ui.console.menu;

import pt.ipp.isep.dei.lapr3.project.controller.TreeController;
import pt.ipp.isep.dei.lapr3.project.ui.console.BSTUI;
import pt.ipp.isep.dei.lapr3.project.ui.console.SearchOpMaterialUI;
import pt.ipp.isep.dei.lapr3.project.ui.console.UpdateQuantityForMaterialUI;

import java.util.Scanner;

/**
 * The {@code TreeUI} class serves as the user interface for managing the production tree creation process.
 */
public class TreeUI implements Runnable {
    private final TreeController controller;

    /**
     * Constructs a new {@code TreeUI} instance and initializes the {@link TreeController}.
     */
    public TreeUI() {
        controller = new TreeController();
    }

    /**
     * Starts the user interface to create the production tree.
     */
    @Override
    public void run() {
        System.out.println("\n****** Production Tree Management ******\n");

        boolean exit = false;
        Scanner scanner = new Scanner(System.in);

        while (!exit) {
            StringBuilder menuBuilder = new StringBuilder();
            menuBuilder.append("\n╔═════════════════════════════════════════════════════════╗\n");
            menuBuilder.append("║                       MENU OPTIONS                      ║\n");
            menuBuilder.append("╠═════════════════════════════════════════════════════════╣\n");
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "1", "Create Tree"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "2", "View Tree Log"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "3", "Quality Checks"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "4", "Total quantity of materials"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "5", "Quantities of materials (BST)"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "6", "View Critical Path Operations"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "7", "Export BOO"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "8", "Export BOM"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "9", "Simulate Production Process"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "10", "Get info of an item or operation"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "11", "Update the quantity of an item"));
            menuBuilder.append(String.format("║ %-2s │ %-50s ║%n", "0", "Return to Main Menu"));
            menuBuilder.append("╚═════════════════════════════════════════════════════════╝\n");

            System.out.println(menuBuilder.toString());
            System.out.print("Choose an option: ");


        int choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            switch (choice) {
                case 1:
                    createTreeMenu();
                    break;
                case 2:
                    viewTreeLog();
                    break;
                case 3:
                    performQualityChecks();
                    break;
                case 4:
                    displayTotalMaterials();
                    break;
                case 5:
                    if (controller.getProductionTree() != null)  {
                        new BSTUI(controller).run();
                    } else {
                        System.out.println("\nCreate a tree first.\n");
                    }
                    break;
                case 6:
                    displayCriticalPathMenu();
                    break;
                case 7:
                    exportBOOGraphviz();
                    break;
                case 8:
                    exportBOM();
                    break;
                case 9:
                    loadProductionData();
                    break;
                case 10:
                    new SearchOpMaterialUI(controller).run();
                    break;
                case 11:
                    new UpdateQuantityForMaterialUI(controller).run();
                    break;
                case 0:
                    exit = true;
                    new ProductionManagerUI().run();
                    break;
                default:
                    System.out.println("Invalid option. Please try again.\n");
            }
        }

        scanner.close();
    }

    /**
     * Handles the "Create Tree" menu option.
     */
    private void createTreeMenu() {
        boolean operationStatus = controller.createTree();

        if (operationStatus) {
            System.out.println("\nTree created successfully!\n");
        } else {
            System.out.println("\nTree creation failed!\n");
        }
    }

    /**
     * Handles the "Quality Checks" menu option.
     */
    private void performQualityChecks() {
        if (controller.getProductionTree() == null) {
            System.out.println("Tree has not been created yet. Please create the tree first.");
            return;
        }

        System.out.println("\n--- Quality Checks ---");
        controller.getProductionTree().qualityCheckByPriorityInteractive();
    }

    /**
     * Displays the total quantity of materials.
     */
    private void displayTotalMaterials() {
        String totalMaterials = controller.getMaterials();
        System.out.println(totalMaterials);
    }

    /**
     * Carrega os dados de produção.
     */
    private void loadProductionData() {
    }

    /**
     * Handles the "Export Tree to Graphviz" menu option.
     */
    private void exportBOOGraphviz() {
        if (controller.getProductionTree() == null) {
            System.out.println("Tree has not been created yet. Please create the tree first.");
            return;
        }

        try {
            String outputDotFile = "boo.dot";
            String outputImageFile = "boo.png";

            boolean success = controller.exportTreeToGraphviz(outputDotFile, outputImageFile);

            if (success) {
                System.out.println("\nTree exported successfully:");
                System.out.println("  DOT file: " + outputDotFile);
                System.out.println("  Image file: " + outputImageFile);
            } else {
                System.out.println("Failed to export tree.");
            }
        } catch (Exception e) {
            System.err.println("Error exporting tree: " + e.getMessage());
        }
    }

    /**
     * Handles the "Export BOM" menu option.
     */
    private void exportBOM() {
        if (controller.getProductionTree() == null) {
            System.out.println("Tree has not been created yet. Please create the tree first.");
            return;
        }

        try {
            String outputDotFile = "bom.dot";
            String outputImageFile = "bom.png";

            boolean success = controller.exportBOM(outputDotFile, outputImageFile);

            if (success) {
                System.out.println("\nTree exported successfully:");
                System.out.println("  DOT file: " + outputDotFile);
                System.out.println("  Image file: " + outputImageFile);
            } else {
                System.out.println("Failed to export tree.");
            }
        } catch (Exception e) {
            System.err.println("Error exporting tree: " + e.getMessage());
        }
    }

    /**
     * Handles the "View Critical Path Operations" menu option.
     */
    private void displayCriticalPathMenu() {
        if (controller.getProductionTree() == null) {
            System.out.println("Tree has not been created yet. Please create the tree first.");
            return;
        }

        controller.displayCriticalPath();
    }

    /**
     * Handles the "View Tree Log" menu option.
     */
    private void viewTreeLog() {
        if (controller.getProductionTree() != null) {
            System.out.println(controller.getTreeLog());
        } else {
            System.out.println("\nCreate a tree first.\n");
        }
    }
}
