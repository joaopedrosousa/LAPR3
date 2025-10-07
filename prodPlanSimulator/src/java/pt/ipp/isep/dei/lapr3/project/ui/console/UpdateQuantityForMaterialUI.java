package pt.ipp.isep.dei.lapr3.project.ui.console;

import pt.ipp.isep.dei.lapr3.project.controller.TreeController;
import pt.ipp.isep.dei.lapr3.project.domain.ProductionNode;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

/**
 * The type Update quantity for material ui.
 */
public class UpdateQuantityForMaterialUI implements Runnable {
    private final TreeController controller;

    /**
     * Instantiates a new Update quantity for material ui.
     *
     * @param controller the controller
     */
    public UpdateQuantityForMaterialUI(TreeController controller) {
        this.controller = controller;
    }

    /**
     * Runs the user interface for updating the quantity of a material in the production tree.
     * Displays a menu for the user to choose an item to update, and then updates its quantity.
     */
    @Override
    public void run() {
        if (controller.getProductionTree() != null) {
            System.out.println("\n╔════════════════════════════════════════════════════════════════════╗");
            System.out.println("║                   Choose the Item to Update                        ║");
            System.out.println("╚════════════════════════════════════════════════════════════════════╝");

            Map<Integer, String> itemList = controller.showListForSearch(true);
            Map<Integer, Map.Entry<Integer, String>> options = showItemsOrOperations(itemList);

            int choice = getOption(itemList.size() - 1);

            updateQuantity(options.get(choice).getKey());

            ProductionNode node = controller.getItemNode(options.get(choice).getKey(), controller.isRawMaterial(options.get(choice).getKey()));

            System.out.println("\n╔══════════════════════════════════════════════════════════════════════════════╗");
            System.out.println("║                           Update Completed!                                  ║");
            System.out.println("╠══════════════════════════════════════════════════════════════════════════════╣");
            System.out.printf("║ %-10s │ %-50s │ %-10s ║%n", "ID", "Name", "Quantity");
            System.out.println("╠══════════════════════════════════════════════════════════════════════════════╣");
            System.out.printf("║ %-10d │ %-50s │ %-10.3f ║%n",
                    options.get(choice).getKey(),
                    options.get(choice).getValue(),
                    node.getItemQuantity());
            System.out.println("╚══════════════════════════════════════════════════════════════════════════════╝");
        } else {
            System.out.println("Create a Tree First!");
        }
    }

    /**
     * Updates the quantity of a material by its ID.
     *
     * @param id The ID of the item to update.
     */
    private void updateQuantity(Integer id) {
        boolean rawMaterial = controller.isRawMaterial(id);
        ProductionNode node = controller.getItemNode(id, rawMaterial);

        double newQuantity = readNewQuantity();
        node.setItemQuantity(newQuantity);

        if (rawMaterial) {
            node.updateMaterialQuantity(id, (float) newQuantity);
        }
    }

    /**
     * Reads the new quantity input from the user, ensuring it is a valid, non-negative number.
     *
     * @return The new quantity entered by the user.
     */
    private double readNewQuantity() {
        Scanner read = new Scanner(System.in);

        double newQuantity = -1;
        boolean valid = false;

        System.out.println("Enter the New Quantity");

        while (!valid) {
            System.out.print("\nEnter the new quantity: ");
            try {
                newQuantity = read.nextDouble();
                if (newQuantity >= 0) {
                    valid = true;
                } else {
                    System.out.println("Quantity must be non-negative. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                read.next(); // Clear invalid input
            }
        }

        return newQuantity;
    }

    /**
     * Reads and validates the user’s option choice, ensuring it is within the valid range.
     *
     * @param max The maximum valid option number.
     * @return The user’s choice as an integer.
     */
    private int getOption(int max) {
        Scanner read = new Scanner(System.in);

        int option = -1;
        boolean valid = false;

        while (!valid) {
            System.out.print("\nType your choice: ");
            try {
                option = read.nextInt();
                if (option >= 0 && option <= max) {
                    valid = true;
                } else {
                    System.out.println("Select a valid number.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid choice. Please try again.");
                read.next(); // Clear invalid input
            }
        }
        return option;
    }

    /**
     * Displays a list of items (materials) or operations to the user and returns the options.
     *
     * @param itemList A map of item IDs to item names.
     * @return A map of the options, with index as the key and the item ID/name pair as the value.
     */
    private Map<Integer, Map.Entry<Integer, String>> showItemsOrOperations(Map<Integer, String> itemList) {
        int index = 0;
        Map<Integer, Map.Entry<Integer, String>> options = new HashMap<>();

        System.out.println("\n╔═════════════════════════════════════════════════════════════════════════╗");
        System.out.printf("║ %-5s │ %-10s │ %-50s ║%n", "Index", "ID", "Name");
        System.out.println("╠═══════╤════════════╤════════════════════════════════════════════════════╣");
        for (Map.Entry<Integer, String> entry : itemList.entrySet()) {
            System.out.printf("║ %-5d │ %-10d │ %-50s ║%n", index, entry.getKey(), entry.getValue());
            options.put(index, entry);
            index++;
        }
        System.out.println("╚═════════════════════════════════════════════════════════════════════════╝");

        return options;
    }
}
