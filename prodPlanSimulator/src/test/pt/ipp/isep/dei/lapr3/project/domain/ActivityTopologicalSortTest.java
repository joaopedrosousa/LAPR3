package pt.ipp.isep.dei.lapr3.project.domain;

import org.junit.jupiter.api.Test;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ActivityTopologicalSortTest {

    @Test
    void testCycleDetection() {
        // Create activities with a cycle
        Activity activityA = new Activity("A", "Activity A", 2.0, "days", 100, List.of("C")); // A depends on C
        Activity activityB = new Activity("B", "Activity B", 3.0, "days", 200, List.of("A")); // B depends on A
        Activity activityC = new Activity("C", "Activity C", 4.0, "days", 300, List.of("B")); // C depends on B
        Activity start = new Activity("Start", "Start Activity", 0.0, "days", 0, List.of());
        Activity end = new Activity("End", "End Activity", 0.0, "days", 0, List.of("A", "B", "C"));

        // Create a list of activities
        List<Activity> activities = new ArrayList<>();
        activities.add(start);
        activities.add(activityA);
        activities.add(activityB);
        activities.add(activityC);
        activities.add(end);

        // Assert that the topological sort throws an exception
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            ActivityTopologicalSort.performTopologicalSort(activities);
        });

        assertEquals("The graph has a cycle, topological sort is not possible.", exception.getMessage());
    }

    @Test
    void testMissingStartOrEnd() {
        // Arrange: Create a list missing Start or End
        Activity a = new Activity("A", "Activity A", 3, "days", 100, Collections.emptyList());
        Activity b = new Activity("B", "Activity B", 2, "days", 200, List.of("A"));

        List<Activity> activities = List.of(a, b);

        // Act & Assert: Expect an exception for missing Start and End
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> ActivityTopologicalSort.performTopologicalSort(activities));

        assertEquals("Start and End activities must be included in the list.", exception.getMessage());
    }


    @Test
    void testEmptyActivityList() {
        // Act & Assert: Sorting an empty list should throw an exception
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> ActivityTopologicalSort.performTopologicalSort(Collections.emptyList()));

        assertEquals("Start and End activities must be included in the list.", exception.getMessage());
    }

    @Test
    void testSingleActivityStartEndOnly() {
        // Arrange: Start and End only
        Activity start = new Activity("Start", "Start activity", 0, "days", 0, Collections.emptyList());
        Activity end = new Activity("End", "End activity", 0, "days", 0, List.of("Start"));

        List<Activity> activities = List.of(start, end);

        // Act: Perform topological sort
        List<Activity> sorted = ActivityTopologicalSort.performTopologicalSort(activities);

        // Assert: The sorted list should only contain Start and End
        assertEquals(List.of(start, end), sorted);
    }

    @Test
    void testDisconnectedGraph() {
        // Arrange: Create activities where one is disconnected
        Activity start = new Activity("Start", "Start Activity", 0.0, "days", 0, List.of());
        Activity activityA = new Activity("A", "Activity A", 2.0, "days", 100, List.of("Start"));
        Activity activityB = new Activity("B", "Activity B", 3.0, "days", 200, List.of("A"));
        Activity disconnected = new Activity("X", "Disconnected Activity", 1.0, "days", 50, List.of());
        Activity end = new Activity("End", "End Activity", 0.0, "days", 0, List.of("B"));

        List<Activity> activities = List.of(start, activityA, activityB, disconnected, end);

        // Act & Assert: Sorting should throw an exception
        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> ActivityTopologicalSort.performTopologicalSort(activities));

        assertEquals("The graph has a cycle, topological sort is not possible.", exception.getMessage());
    }

}