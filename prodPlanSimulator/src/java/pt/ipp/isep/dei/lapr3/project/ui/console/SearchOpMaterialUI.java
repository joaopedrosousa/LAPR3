package pt.ipp.isep.dei.lapr3.project.ui.console;

import pt.ipp.isep.dei.lapr3.project.controller.TreeController;
import pt.ipp.isep.dei.lapr3.project.domain.ProductionNode;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

/**
 * The type Search op material ui.
 */
public class SearchOpMaterialUI implements Runnable {
    private final TreeController controller;

    /**
     * Instantiates a new Search op material ui.
     *
     * @param controller the controller
     */
    public SearchOpMaterialUI(TreeController controller) {
        this.controller = controller;
    }

    /**
     * Runs the user interface for searching materials and operations by type.
     * Prompts the user to select a search option and starts the search based on the choice.
     */
    @Override
    public void run() {
        if (controller.getProductionTree() != null) {
            System.out.println("\nChoose the type of search.");
            System.out.println("1 - search a material by name");
            System.out.println("2 - search a operation by name");
            System.out.println("3 - search by id");
            System.out.print("Option: ");
            int option = readOption();
            startSearch(option);
        } else {
            System.out.println("\nCreate a tree first.\n");
        }
    }

    /**
     * Reads and validates the user’s option choice for searching materials or operations.
     * Ensures the option is between 1 and the maximum valid option.
     *
     * @param max The maximum valid option number.
     * @return The user’s choice as an integer.
     */
    private int getOption(int max) {
        Scanner read = new Scanner(System.in);

        int option = 0;
        boolean valid = false;
        do {
            System.out.print("\nType your choice: ");
            try {
                option = read.nextInt();

                if (option < 0 || option > max) {
                    System.out.print("Select a valid number: ");
                } else {
                    valid = true;
                }
            } catch (InputMismatchException e) {
                System.out.print("Invalid choice. Please try again: ");
                read.next();

            }
        } while (!valid);
        return option;
    }

    /**
     * Starts the search based on the user's selected option.
     * It handles searching materials by name, operations by name, or by ID.
     *
     * @param option The user's choice for the type of search.
     */
    private void startSearch(int option) {
        switch (option) {
            case 1:
                Integer selectedItemID = chooseItem();
                getItemInfo(selectedItemID);
                break;
            case 2:
                Integer selectedOperationID = chooseOperation();
                getOperationInfo(selectedOperationID);
                break;
            case 3:
                try {
                    Integer id = readID();
                    if (controller.isItemOrOperation(id)) {
                        getItemInfo(id);
                    } else {
                        getOperationInfo(id);
                    }
                } catch (NullPointerException e) {
                    System.out.println("╔════════════════════════════════════════════════╗");
                    System.out.println("║ The provided ID does not exist in the system. ║");
                    System.out.println("╚════════════════════════════════════════════════╝");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    /**
     * Reads the ID input from the user and ensures it is an integer.
     *
     * @return The valid ID entered by the user.
     */
    private Integer readID() {
        Scanner read = new Scanner(System.in);
        Integer id = null;

        while (id == null) {
            System.out.print("\nEnter ID (integer only): ");

            if (read.hasNextInt()) {
                id = read.nextInt();
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                read.next();
            }
        }

        return id;
    }

    /**
     * Prompts the user to choose an operation from a list of available operations.
     *
     * @return The ID of the selected operation.
     */
    private Integer chooseOperation() {
        Map<Integer, String> operationList = controller.showListForSearch(false); // false for operations

        Map<Integer, Map.Entry<Integer, String>> options = showItemsOrOperations(operationList);
        int choice = getOption(operationList.size() - 1);

        return options.get(choice).getKey();
    }

    /**
     * Prompts the user to choose a material from a list of available materials.
     *
     * @return The ID of the selected material.
     */
    private Integer chooseItem() {
        Map<Integer, String> itemList = controller.showListForSearch(true); // true for items

        Map<Integer, Map.Entry<Integer, String>> options = showItemsOrOperations(itemList);
        int choice = getOption(itemList.size() - 1);

        return options.get(choice).getKey();
    }

    /**
     * Displays a list of items or operations and returns the options for the user to choose from.
     *
     * @param itemList A map of item IDs to item names or operation IDs to operation names.
     * @return A map of options with index as the key and the item ID/name pair as the value.
     */
    private Map<Integer, Map.Entry<Integer, String>> showItemsOrOperations(Map<Integer, String> itemList) {
        int index = 0;
        Map<Integer, Map.Entry<Integer, String>> options = new HashMap<>();
        System.out.println();
        System.out.println("╔═══════════════════════════════════════════════════════════════╗");
        System.out.printf("║ %-5s │ %-10s │ %-40s ║%n", "Index", "ID", "Name");
        System.out.println("╠═══════╤════════════╤══════════════════════════════════════════╣");
        for (Map.Entry<Integer, String> entry : itemList.entrySet()) {
            System.out.printf("║ %-5d │ %-10d │ %-40s ║%n", index, entry.getKey(), entry.getValue());
            options.put(index, entry);
            index++;
        }
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");
        return options;
    }

    /**
     * Displays detailed information about the selected material, including its parent operation and quantity.
     *
     * @param selectedItemID The ID of the selected material.
     */
    public void getItemInfo(Integer selectedItemID) {
        boolean rawMaterial = controller.isRawMaterial(selectedItemID);
        ProductionNode node = controller.getItemNode(selectedItemID, rawMaterial);
        String[] parent = controller.getParentItem(node, selectedItemID, rawMaterial);
        printItemInfo(parent[0], selectedItemID, parent[1]);
    }

    /**
     * Displays detailed information about the selected operation, including its parent operation.
     *
     * @param selectedOperationID The ID of the selected operation.
     */
    public void getOperationInfo(Integer selectedOperationID) {
        ProductionNode node = controller.getOperationNode(selectedOperationID);
        String parentName = controller.getParentOperation(node);
        printOperationInfo(parentName, selectedOperationID);
    }

    /**
     * Displays the operation details, including the operation description and parent operation.
     *
     * @param parentName The name of the parent operation, or null if not available.
     * @param selectedOperationID The ID of the selected operation.
     */
    private void printOperationInfo(String parentName, Integer selectedOperationID) {
        System.out.println("\n╔═════════════════════════════════════════════════════════════════╗");
        System.out.println("║                        OPERATION DETAILS                        ║");
        System.out.println("╠═════════════════════════════════════════════════════════════════╣");
        System.out.printf("║ %-20s │ %-40s ║%n", "Description", controller.getOperationDescriptionByID(selectedOperationID));
        System.out.println("╠═════════════════════════════════════════════════════════════════╣");
        System.out.printf("║ %-20s │ %-40s ║%n", "Parent Operation", parentName != null ? parentName : "Not Available");
        System.out.println("╚═════════════════════════════════════════════════════════════════╝");
    }

    /**
     * Displays the material details, including the material name, quantity, and parent operation.
     *
     * @param parentName The name of the parent operation, or null if not available.
     * @param selectedItemID The ID of the selected material.
     * @param quantity The quantity of the material.
     */
    private void printItemInfo(String parentName, Integer selectedItemID, String quantity) {
        System.out.println("\n╔═════════════════════════════════════════════════════════════════╗");
        System.out.println("║                         MATERIAL DETAILS                        ║");
        System.out.println("╠═════════════════════════════════════════════════════════════════╣");
        System.out.printf("║ %-20s │ %-40s ║%n", "Material Name", controller.getItemName(selectedItemID));
        System.out.printf("║ %-20s │ %-40s ║%n", "Quantity", quantity);
        System.out.println("╠═════════════════════════════════════════════════════════════════╣");
        System.out.printf("║ %-20s │ %-40s ║%n", "Parent Operation", parentName != null ? parentName : "Not Available");
        System.out.println("╚═════════════════════════════════════════════════════════════════╝");
    }

    /**
     * Reads and validates the user's option choice for the search type, ensuring it is between 1 and 3.
     *
     * @return The user's choice as an integer.
     */
    private int readOption() {
        Scanner read = new Scanner(System.in);
        int option = 0;
        boolean valid = false;

        while (!valid) {

            try {
                option = read.nextInt();

                if (option >= 1 && option <= 3) {
                    valid = true;
                } else {
                    System.out.println("\nInvalid choice.\n");
                    System.out.print("Option: ");
                }
            } catch (InputMismatchException e) {
                System.out.print("\nInvalid input. Please enter a number (1, 2, or 3). ");
                read.next();
            }
        }
        return option;
    }
}
