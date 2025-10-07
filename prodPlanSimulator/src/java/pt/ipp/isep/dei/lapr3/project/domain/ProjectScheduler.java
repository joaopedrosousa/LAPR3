package pt.ipp.isep.dei.lapr3.project.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * The type Project scheduler.
 */
public class ProjectScheduler {

    private List<Activity> activities;
    private int projectDuration;

    /**
     * Instantiates a new Project scheduler.
     *
     * @param activities the activities
     */
    public ProjectScheduler(List<Activity> activities) {
        this.activities = activities;
        this.projectDuration = 0;
    }

    /**
     * Calculate times.
     * * Complexidade: O(n)
     */
    public void calculateTimes() {
        ActivityTopologicalSort topologicalSort = new ActivityTopologicalSort();
        List<Activity> topOrder = topologicalSort.performTopologicalSort(activities);// O(n)

        calculateEarliestTimes(topOrder);// O(n)
        calculateLatestTimes(topOrder);// O(n)
        calculateSlack(topOrder);// O(n)
    }

    /**
     * Calculate earliest times.
     * Complexidade: O(n)
     */
    private void calculateEarliestTimes(List<Activity> topOrder) {
        for (Activity activity : topOrder) {// O(n)
            double earliestStart = 0;

            for (String predId : activity.getPredecessors()) {// O(n)
                Activity predActivity = findActivityById(predId);// O(n)
                if (predActivity != null) {
                    earliestStart = Math.max(earliestStart, predActivity.getEarliestFinish());
                }
            }

            activity.setEarliestStart(earliestStart);
            activity.setEarliestFinish(earliestStart + activity.getDuration());
        }

        projectDuration = (int) topOrder.stream()
                .mapToDouble(Activity::getEarliestFinish)
                .max()
                .orElse(0);// O(n)
    }

    /**
     * Calculate latest times.
     * Complexidade: O(n)
     */
    private void calculateLatestTimes(List<Activity> topOrder) {
        Collections.reverse(topOrder);// O(n)

        for (Activity activity : topOrder) {// O(n)
            double latestFinish;

            if (getSuccessors(activity).isEmpty()) {// O(n)
                latestFinish = projectDuration;
            } else {
                latestFinish = getSuccessors(activity).stream()
                        .mapToDouble(Activity::getLatestStart)
                        .min()
                        .orElse(projectDuration);// O(n)
            }

            activity.setLatestFinish(latestFinish);
            activity.setLatestStart(latestFinish - activity.getDuration());
        }
    }

    /**
     * Calculate slack.
     * Complexidade: O(n)
     */
    private void calculateSlack(List<Activity> topOrder) {
        for (Activity activity : topOrder) {// O(n)
            double slack = activity.getLatestStart() - activity.getEarliestStart();
            activity.setSlack(slack);
        }
    }

    /**
     * Find activity by ID.
     * Complexidade: O(n)
     */
    private Activity findActivityById(String id) {
        return activities.stream()
                .filter(activity -> Objects.equals(activity.getId(), id))
                .findFirst()
                .orElse(null);// O(n)
    }

    /**
     * Get successors.
     * Complexidade: O(n)
     */
    private List<Activity> getSuccessors(Activity activity) {
        List<Activity> successors = new ArrayList<>();
        for (Activity a : activities) {// O(n)
            if (a.getPredecessors().contains(activity.getId())) {// O(n)
                successors.add(a);
            }
        }
        return successors;
    }

    /**
     * Gets project duration.
     *
     * @return the project duration
     */
    public int getProjectDuration() {
        return projectDuration;
    }

    /**
     * Display times.
     */
    public void displayTimes() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                         ACTIVITY SCHEDULE:                    ║");
        System.out.println("╠═══════════════════════════════════════════════════════════════╣");
        System.out.printf("║ %-8s %-25s %-4s %-4s %-4s %-4s %-6s ║%n",
                "ID", "Description", "ES", "EF", "LS", "LF", "Slack");
        System.out.println("╠───────────────────────────────────────────────────────────────╣");

        ActivityTopologicalSort topologicalSort = new ActivityTopologicalSort();
        for (Activity activity : topologicalSort.performTopologicalSort(activities)) {
            double slack = activity.getSlack();

            System.out.printf("║ %-8s %-25s %-4.0f %-4.0f %-4.0f %-4.0f %-6.0f ║%n",
                    activity.getId(),
                    activity.getDescription().length() > 25 ? activity.getDescription().substring(0, 22) + "..." : activity.getDescription(),
                    activity.getEarliestStart(),
                    activity.getEarliestFinish(),
                    activity.getLatestStart(),
                    activity.getLatestFinish(),
                    slack);
        }

        System.out.println("╠═══════════════════════════════════════════════════════════════╣");
        System.out.println("║                    PROJECT SCHEDULE ANALYSIS                  ║");
        System.out.println("╠═══════════════════════════════════════════════════════════════╣");
        System.out.printf("║ Total Project Duration: %-6d time units                     ║%n", projectDuration);
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");
    }

    /**
     * Gets activities.
     *
     * @return the activities
     */
    public List<Activity> getActivities() {
        return activities;
    }

    /**
     * Identify critical path.
     * Complexidade: O(n)
     */
    public void identifyCriticalPath() {
        if (activities.isEmpty()) {
            System.out.println("No activities to process.");
            return;
        }

        calculateTimes();// O(n)

        List<List<Activity>> criticalPaths = findCriticalPaths();// O(n)

        System.out.println("\n╔═══════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                         CRITICAL PATH ANALYSIS                            ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════════════════╝");

        int pathIndex = 1;
        for (List<Activity> path : criticalPaths) {// O(n)
            System.out.printf("Critical Path #%d:%n", pathIndex++);
            System.out.println("╔═══════════════════════════════════════════════════════════════════════════╗");
            for (Activity activity : path) {// O(n)
                System.out.printf("║ %-8s %-25s                                        ║%n",
                        activity.getId(),
                        activity.getDescription().length() > 25 ? activity.getDescription().substring(0, 22) + "..." : activity.getDescription());
            }
            System.out.println("╚═══════════════════════════════════════════════════════════════════════════╝");
        }


        System.out.println("\nTotal Project Duration: " + projectDuration + " time units.");
    }

    /**
     * Find critical paths.
     * Complexidade: O(n)
     */
    List<List<Activity>> findCriticalPaths() {// O(n)
        List<List<Activity>> criticalPaths = new ArrayList<>();
        List<Activity> currentPath = new ArrayList<>();

        for (Activity activity : activities) {
            if (activity.getPredecessors().isEmpty() && activity.getSlack() == 0) {
                findPaths(activity, currentPath, criticalPaths);// O(n)
            }
        }
        return criticalPaths;
    }

    /**
     * Find paths recursively.
     * Complexidade: O(n)
     */
    private void findPaths(Activity activity, List<Activity> currentPath, List<List<Activity>> criticalPaths) {
        currentPath.add(activity);

        if (getSuccessors(activity).isEmpty()) {// O(n)
            criticalPaths.add(new ArrayList<>(currentPath));// O(n)
        } else {
            for (Activity successor : getSuccessors(activity)) {// O(n)
                if (successor.getSlack() == 0) {
                    findPaths(successor, currentPath, criticalPaths);
                }
            }
        }
        currentPath.remove(currentPath.size() - 1);
    }
}

/**
 *A complexidade geral no pior caso será O(n²),
 *onde n representa o número total de atividades e dependências (vértices + arestas).
 * **/