package pt.ipp.isep.dei.lapr3.project.domain.graph;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.lapr3.project.controller.GraphController;
import pt.ipp.isep.dei.lapr3.project.domain.Activity;
import pt.ipp.isep.dei.lapr3.project.ui.console.SimulateProjectDelaysUI;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link SimulateProjectDelaysUI} class.
 *
 * This class ensures that the functionality for simulating and updating project delays is correctly implemented.
 * It includes tests for methods handling activity selection, duration updates, and user input parsing.
 */
public class SimulateProjectDelaysTest {

    private GraphController controller;
    private SimulateProjectDelaysUI simulateUI;
    List<Activity> activities = new ArrayList<>();

    /**
     * Sets up the test environment before each test.
     *
     * This method initializes the {@link GraphController} and {@link SimulateProjectDelaysUI},
     * and creates a sample list of activities with dependencies.
     */
    @BeforeEach
    void setUp() {
        controller = new GraphController();

        activities.add(new Activity("A1", "Start", 0, "days", 0, List.of()));
        activities.add(new Activity("A2", "Task A", 3, "days", 100, List.of("A1")));
        activities.add(new Activity("A3", "Task B", 2, "days", 50, List.of("A1")));
        activities.add(new Activity("A4", "Task C", 5, "days", 150, List.of("A2", "A3")));
        activities.add(new Activity("A5", "End", 0, "days", 0, List.of("A4")));

        controller.setupGraph(activities);
        controller.buildGraph();

        simulateUI = new SimulateProjectDelaysUI(controller, activities);

    }

    /**
     * Tests the method for updating an activity's duration.
     *
     * Validates that the specified activity's duration is successfully updated.
     */
    @Test
    void testUpdateActivityDuration() {

        simulateUI.updateActivityDuration(activities.get(0), 7);

        assertEquals(7, activities.get(0).getDuration(), "Activity duration should have been updated to 7.");
    }

    /**
     * Tests activity selection with valid input.
     *
     * Simulates a valid user input to select an activity and verifies that
     * the correct activity is returned.
     */
    @Test
    void testGetValidActivity_WithValidInput() {
        Scanner scanner = new Scanner("A3\n");
        System.out.println(controller.getGraph());

        Activity selectedActivity = simulateUI.getValidActivity(controller.getGraph(), scanner);

        assertNotNull(selectedActivity, "Selected activity should not be null.");
        assertEquals("A3", selectedActivity.getId(), "Selected activity ID should be 'A3'.");
    }

    /**
     * Tests activity selection with an invalid input followed by a valid input.
     *
     * Simulates a user entering an invalid activity ID first, then entering a valid ID,
     * and verifies that the correct activity is eventually selected.
     */
    @Test
    void testGetValidActivity_WithInvalidInputThenValidInput() {
        Scanner scanner = new Scanner("InvalidID\nA4\n");

        Activity selectedActivity = simulateUI.getValidActivity(controller.getGraph(), scanner);

        assertNotNull(selectedActivity, "Selected activity should not be null.");
        assertEquals("A4", selectedActivity.getId(), "Selected activity ID should be 'A4'.");
    }

    /**
     * Tests duration input with valid input.
     *
     * Simulates a user entering a valid duration for an activity and
     * verifies that the correct duration is returned.
     */
    @Test
    void testGetValidDuration_WithValidInput() {
        Scanner scanner = new Scanner("4.5\n");

        double newDuration = simulateUI.getValidDuration(scanner, activities.get(1));

        assertEquals(4.5, newDuration, "New duration should match the entered value.");
    }

    /**
     * Tests duration input with multiple invalid inputs followed by a valid input.
     *
     * Simulates a user entering invalid durations (e.g., non-numeric input or negative values)
     * before finally entering a valid duration, and verifies that the method returns the correct value.
     */
    @Test
    void testGetValidDuration_WithInvalidInputThenValidInput() {
        Scanner scanner = new Scanner("invalid\n-2\n3.5\n");

        double newDuration = simulateUI.getValidDuration(scanner, activities.get(1));

        assertEquals(3.5, newDuration, "New duration should be correctly parsed after invalid inputs.");
    }
}