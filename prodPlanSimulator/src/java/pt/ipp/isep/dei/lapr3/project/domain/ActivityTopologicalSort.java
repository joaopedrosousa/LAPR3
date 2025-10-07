package pt.ipp.isep.dei.lapr3.project.domain;

import java.util.*;

/**
 * Class that performs topological sorting of activities based on their dependencies
 * using Kahn's Algorithm (BFS-based approach).
 */
public class ActivityTopologicalSort {

    /**
     * Performs topological sorting on the list of activities.
     *
     * @param activities List of activities to sort.
     * @return A list of activities in topologically sorted order.
     */
    public static List<Activity> performTopologicalSort(List<Activity> activities) {
        // Find Start and End activities
        Activity startActivity = findActivityById("Start", activities); //O(N)
        Activity endActivity = findActivityById("End", activities); //O(N)

        if (startActivity == null || endActivity == null) {
            throw new IllegalArgumentException("Start and End activities must be included in the list.");
        }

        Map<Activity, Integer> inDegreeMap = new HashMap<>(); //O(1)
        Queue<Activity> queue = new LinkedList<>(); //O(1)
        List<Activity> sortedActivities = new ArrayList<>();//O(1)

        for (Activity activity : activities) { //O(N)
            inDegreeMap.put(activity, 0);
        }

        for (Activity activity : activities) { //O(N+M*N)
            for (String predId : activity.getPredecessors()) {
                Activity predecessor = findActivityById(predId, activities);
                if (predecessor != null) {
                    inDegreeMap.put(activity, inDegreeMap.get(activity) + 1);
                }
            }
        }

        for (Map.Entry<Activity, Integer> entry : inDegreeMap.entrySet()) { //O(N)
            if (entry.getValue() == 0 && !entry.getKey().equals(startActivity) && !entry.getKey().equals(endActivity)) {
                queue.add(entry.getKey());
            }
        }

        sortedActivities.add(startActivity);

        int numProcessed = 1;

        while (!queue.isEmpty()) { //O(N^2)
            Activity current = queue.poll();
            sortedActivities.add(current);
            numProcessed++;

            for (Activity successor : getSuccessors(current, activities)) {
                int newInDegree = inDegreeMap.get(successor) - 1;
                inDegreeMap.put(successor, newInDegree);

                if (newInDegree == 0 && !successor.equals(endActivity)) {
                    queue.add(successor);
                }
            }
        }

        sortedActivities.add(endActivity); //O(1)
        numProcessed++;

        if (numProcessed != activities.size()) {  //O(1)
            throw new IllegalStateException("The graph has a cycle, topological sort is not possible.");
        }

        return sortedActivities;
    }

    /**
     * Finds an activity by its ID.
     *
     * @param id         The ID of the activity to find.
     * @param activities The list of activities.
     * @return The activity if found, or null if not found.
     */
    private static Activity findActivityById(String id, List<Activity> activities) {
        for (Activity activity : activities) {
            if (Objects.equals(activity.getId(), id)) {
                return activity;
            }
        }
        return null;
    }

    /**
     * Gets the successors of an activity, i.e., activities that depend on the given activity.
     *
     * @param activity   The activity to find successors for.
     * @param activities The list of all activities.
     * @return A list of successor activities.
     */
    private static List<Activity> getSuccessors(Activity activity, List<Activity> activities) {
        List<Activity> successors = new ArrayList<>();
        for (Activity a : activities) {
            if (a.getPredecessors().contains(activity.getId())) {
                successors.add(a);
            }
        }
        return successors;
    }
}

//Total Complexity
//Initializations and main loops:
//O(n).
//Construction of the in-degree map:
//O(n+m⋅n).
//Queue processing and successors:
//O(n^2 +m)
//Summing up the costs results in:
//O(n+m⋅n+n^2+m)
//For large values of n, the dominant complexity is O(n^2)
//Final Complexity:
//O(n^2)