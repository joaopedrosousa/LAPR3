package pt.ipp.isep.dei.lapr3.project.ui.console;

import pt.ipp.isep.dei.lapr3.project.controller.BSTController;
import pt.ipp.isep.dei.lapr3.project.controller.TreeController;
import pt.ipp.isep.dei.lapr3.project.domain.MaterialsBST;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * The type Bstui.
 */
public class BSTUI implements Runnable{
    private TreeController treeController;
    private BSTController controller;

    /**
     * Instantiates a new Bstui.
     *
     * @param treeController the tree controller
     */
    public BSTUI(TreeController treeController) {
        this.treeController = treeController;
        controller = new BSTController(treeController);
    }

    @Override
    public void run() {
        StringBuilder menuBuilder = new StringBuilder();
        menuBuilder.append("\n╔═════════════════════════════════════╗\n");
        menuBuilder.append("║                  OPTIONS            ║\n");
        menuBuilder.append("╠═════════════════════════════════════╣\n");
        menuBuilder.append(String.format("║ %-2s │ %-30s ║%n", "1", "Increasing Order"));
        menuBuilder.append(String.format("║ %-2s │ %-30s ║%n", "2", "Decreasing Order"));
        menuBuilder.append("╚═════════════════════════════════════╝\n");

        System.out.println(menuBuilder.toString());
        selectTypeOfOrder(getOption());
    }


    private void selectTypeOfOrder(int choice) {
        switch (choice) {
            case 1:
                System.out.println("Increasing order" + "\n");
                printItems(controller.generateTreeIncrescingOrder());
                break;

            case 2:
                System.out.println("Decreasing order" +"\n");
                printItems(controller.generateTreeDecrescingOrder());
                break;

            default:
                System.out.println("\nLeaving...");
                break;
        }
    }

    private void printItems(Iterable<MaterialsBST> objectBSTS) {
        for (MaterialsBST object : objectBSTS) {
            System.out.println(object.toString());
        }
        System.out.println();
    }


    private int getOption() {
        Scanner read = new Scanner(System.in);
        int choice = 0;
        boolean valid = false;
        do {
            System.out.print("Type your choice: ");
            try {
                choice = read.nextInt();

                if (choice < 0 || choice > 2) {
                    System.out.print("Select a valid number: ");
                } else {
                    valid = true;
                }
            } catch (InputMismatchException e) {
                System.out.print("Invalid choice. Please try again: ");
                read.next();

            }
        } while (!valid);
        return choice;
    }

}
