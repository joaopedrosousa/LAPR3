package pt.ipp.isep.dei.lapr3.project.domain.graph;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.lapr3.project.controller.GraphController;
import pt.ipp.isep.dei.lapr3.project.domain.Activity;
import pt.ipp.isep.dei.lapr3.project.domain.graph.map.MapGraph;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link GraphController}.
 */
public class GraphControllerTest {


    private GraphController controller;

    /**
     * Sets up the test environment by initializing a {@link GraphController}
     * and creating a list of sample activities.
     */
    @BeforeEach
    void setUp() {
        controller = new GraphController();

        List<Activity> activities = new ArrayList<>();

        activities.add(new Activity("A1", "Start", 0, "days", 0, List.of()));
        activities.add(new Activity("A2", "Task A", 3, "days", 100, List.of("A1")));
        activities.add(new Activity("A3", "Task B", 2, "days", 50, List.of("A1")));
        activities.add(new Activity("A4", "Task C", 5, "days", 150, List.of("A2", "A3")));
        activities.add(new Activity("A5", "End", 0, "days", 0, List.of("A4")));

        controller.setupGraph(activities);

    }

    /**
     * Tests the {@link GraphController#buildGraph()} method by verifying
     * the number of vertices and edges in the graph.
     */
    @Test
    void testBuildGraph() {
        MapGraph<Activity, Double> graph = controller.buildGraph();

        System.out.println(graph);
        assertEquals(7, graph.numVertices(), "The graph must have 7 vertices."); //2 for start and end
        assertEquals(7, graph.numEdges(), "The graph must have 7 edges.");
    }

}
