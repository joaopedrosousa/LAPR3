package pt.ipp.isep.dei.lapr3.project.ui.console;

import pt.ipp.isep.dei.lapr3.project.controller.SimulatorController;

/**
 * The type OrderSimulatorUI.
 * Manages the simulation of order items.
 */
public class OrderSimulatorUI implements Runnable {

    @Override
    public void run() {
        System.out.println("\n****** Order Simulator ******\n");

        try {
            SimulatorController controller = new SimulatorController();
            boolean success = controller.startSimulatorForOrderItems(true);

            if (success) {
                System.out.println(controller.getOutputLog());
            } else {
                System.out.println("❌ Order fulfillment simulation failed. Check the logs for details.");
            }
        } catch (Exception e) {
            System.out.println("❌ Error during order fulfillment simulation: " + e.getMessage());
        }
    }
}
