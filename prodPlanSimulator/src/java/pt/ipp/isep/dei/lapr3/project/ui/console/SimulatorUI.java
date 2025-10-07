package pt.ipp.isep.dei.lapr3.project.ui.console;

import pt.ipp.isep.dei.lapr3.project.controller.SimulatorController;

import java.util.Scanner;

/**
 * The SimulatorUI class serves as the console interface for the simulation program.
 * It prompts the user for input to determine simulation settings, and outputs the results.
 * Implements Runnable to be able to start the simulation in a new thread if needed.
 */
public class SimulatorUI implements Runnable {
    /**
     * The Simulator controller instance used to manage simulation logic and processing.
     */
    private SimulatorController controller;

    /**
     * Constructs a new SimulatorUI and initializes the SimulatorController.
     */
    public SimulatorUI() {
        controller = new SimulatorController();
    }

    /**
     * Runs the user interface for the simulation.
     * Prompts the user to select priority mode, starts the simulator, and displays the results.
     */
    public void run() {
        boolean usePriority = askPriorityMode();
        boolean addNewItems = askAddNewItems();

        System.out.println("\n****** Simulator starting ******\n");
        startController(usePriority, addNewItems);
    }

    private boolean askAddNewItems() {
        Scanner scanner = new Scanner(System.in);
        String input;

        while (true) {
            System.out.print("Do you wish to add the new items from the items.csv file? (yes/no): ");

            input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("yes") || input.equals("y")) {
                return true;
            } else if (input.equals("no") || input.equals("n")) {
                return false;
            } else {
                System.out.println("Invalid input. Please enter 'yes' or 'no'.");
            }
        }
    }

    /**
     * Asks the user if the simulation should run in priority mode.
     * Repeatedly prompts the user until a valid "yes" or "no" response is provided.
     *
     * @return true if the user selects priority mode, false otherwise.
     */
    private boolean askPriorityMode() {
        Scanner scanner = new Scanner(System.in);
        String input;

        while (true) {
            System.out.print("Do you wish to run the simulation in priority mode? (yes/no): ");
            input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("yes") || input.equals("y")) {
                return true;
            } else if (input.equals("no") || input.equals("n")) {
                return false;
            } else {
                System.out.println("Invalid input. Please enter 'yes' or 'no'.");
            }
        }
    }

    /**
     * Starts the simulator with the specified priority mode setting and displays the output log.
     * If the simulation completes successfully, it shows the total production time.
     * Otherwise, it notifies the user of a failure.
     *
     * @param usePriority boolean flag indicating whether the simulation should use priority mode.
     */
    private void startController(boolean usePriority, boolean addNewItems) {
        boolean operationStatus = controller.startSimulator(usePriority, addNewItems);

        System.out.println(controller.getOutputLog());

        if (operationStatus) {
            System.out.println("\nTotal production time = " + controller.getTotalProductionTime() + " unities of time.");
            System.out.println("\nSimulation worked as expected!\n");
        } else {
            System.out.println("\nSimulator failed!");
        }
    }
}

