package pt.ipp.isep.dei.lapr3.project.ui.console;

import pt.ipp.isep.dei.lapr3.project.controller.GraphController;
import pt.ipp.isep.dei.lapr3.project.domain.Activity;
import pt.ipp.isep.dei.lapr3.project.domain.graph.map.MapGraph;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * The type Simulate project delays ui.
 */
public class SimulateProjectDelaysUI implements Runnable{
    private final GraphController graphController;
    private List<Activity> activities;

    /**
     * Instantiates a new Simulate project delays ui.
     *
     * @param graphController the graph controller
     */
    public SimulateProjectDelaysUI(GraphController graphController){
        this.graphController = graphController;
    }

    /**
     * Instantiates a new Simulate project delays ui for testing porpuses.
     *
     * @param graphController the graph controller
     * @param activities      the activities
     */
    public SimulateProjectDelaysUI(GraphController graphController, List<Activity> activities){
        this.graphController = graphController;
        this.activities = activities;
    }


    @Override
    public void run() {
        if (graphController != null){
            activities = graphController.getActivities();
            promptAndUpdateActivityDuration(graphController.getGraph());
        }
    }

    /**
     * Prompt and update activity duration.
     *
     * @param graph the graph
     */
    public void promptAndUpdateActivityDuration(MapGraph<Activity, Double> graph) {
        Scanner scanner = new Scanner(System.in);

        Activity targetActivity = getValidActivity(graph, scanner);

        double newDuration = getValidDuration(scanner, targetActivity);

        updateActivityDuration(targetActivity, newDuration);
    }

    /**
     * Gets valid activity.
     *
     * @param graph   the graph
     * @param scanner the scanner
     * @return the valid activity
     */
    public Activity getValidActivity(MapGraph<Activity, Double> graph, Scanner scanner) {
        Activity targetActivity = null;

        showActivities();

        while (targetActivity == null) {
            System.out.print("Enter the ID of the activity you want to update: ");
            String activityId = scanner.nextLine();

            for (Activity activity : graph.vertices()) {
                if (activity.getId().equals(activityId)) {
                    targetActivity = activity;
                    break;
                }
            }

            if (targetActivity == null) {
                System.out.println("Invalid ID. Please enter a valid activity ID.");
            }
        }

        return targetActivity;
    }

    /**
     * Gets valid duration.
     *
     * @param scanner  the scanner
     * @param activity the activity
     * @return the valid duration
     */
    public double getValidDuration(Scanner scanner, Activity activity) {
        double newDuration = -1;

        while (newDuration < 0) {
            System.out.print("Enter the new duration for activity " + activity.getId() + ": ");
            try {
                newDuration = Double.parseDouble(scanner.nextLine());
                if (newDuration < 0) {
                    System.out.println("Duration cannot be negative. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }

        return newDuration;
    }

    /**
     * Update activity duration.
     *
     * @param activity    the activity
     * @param newDuration the new duration
     */
    public void updateActivityDuration(Activity activity, double newDuration) {
        activity.setDuration(newDuration);
        System.out.println("Duration of activity " + activity.getId() + " updated to " + newDuration);
    }

    /**
     * Shows all the available activities
     */
    private void showActivities() {
        System.out.println("\n╔═════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                 Choose the activity to delay                                ║");
        System.out.println("╠═════════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.printf("║ %-10s │ %-55s │ %-20s ║%n", "ID", "Description", "Current Duration");
        System.out.println("╠════════════╪═════════════════════════════════════════════════════════╪══════════════════════╣");
        for (Activity activity : activities) {
            System.out.printf("║ %-10s │ %-55s │ %-20.2f ║%n",
                    activity.getId(),
                    activity.getDescription(),
                    activity.getDuration());
        }
        System.out.println("╚═════════════════════════════════════════════════════════════════════════════════════════════╝");
    }
}
