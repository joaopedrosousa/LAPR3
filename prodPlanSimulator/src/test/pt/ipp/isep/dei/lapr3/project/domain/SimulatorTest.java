package pt.ipp.isep.dei.lapr3.project.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.lapr3.project.ui.console.utils.Priority;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Simulator} class.
 * This class tests various functionalities of the Simulator,
 * including initialization, simulation running, and validation
 * of results like average processing times and queue statuses.
 */
public class SimulatorTest {

    private List<Article> articles;
    private List<WorkStation> workStations;
    private Simulator simulator;
    private boolean priority;

    /**
     * Sets up the necessary objects for testing before each test case.
     * Initializes articles and workstations.
     */
    @BeforeEach
    public void setUp() {
        articles = new ArrayList<>();
        articles.add(new Article(1, Priority.HIGH, List.of("CUT", "ASSEMBLE")));
        articles.add(new Article(2, Priority.NORMAL, List.of("CUT", "PAINT", "ASSEMBLE")));

        workStations = new ArrayList<>();
        workStations.add(new WorkStation("WS1", "CUT", 10));
        workStations.add(new WorkStation("WS2", "ASSEMBLE", 5));
        workStations.add(new WorkStation("WS3", "PAINT", 15));

        priority = false;

        simulator = new Simulator(articles, workStations, false);
    }

    /**
     * Tests the initialization of the Simulator.
     * Asserts that the simulator instance is not null after creation.
     */
    @Test
    public void testSimulatorInitialization() {
        assertNotNull(simulator);
    }

    /**
     * Tests the runSimulation method of the Simulator.
     * Verifies that the simulation runs successfully
     * and that all operations on articles are completed.
     */
    @Test
    public void testRunSimulation() {
        boolean success = simulator.runSimulation();

        assertTrue(success);
        Article article1 = articles.get(0);
        assertFalse(article1.hasMoreOperations());

        Article article2 = articles.get(1);
        assertFalse(article2.hasMoreOperations());
    }

    /**
     * Tests the movement of articles between operations
     * after running the simulation.
     * Verifies that all articles have completed their operations.
     */
    @Test
    public void testArticleMovementBetweenOperations() {
        simulator.runSimulation();

        Article article1 = articles.get(0);
        Article article2 = articles.get(1);

        assertFalse(article1.hasMoreOperations());
        assertFalse(article2.hasMoreOperations());
    }

    /**
     * Tests that all queues are empty after processing
     * all articles during the simulation.
     */
    @Test
    public void testAllQueuesEmptyAfterProcessing() {
        simulator.runSimulation();

        assertTrue(simulator.areAllQueuesEmpty());
    }

    /**
     * Tests the calculation of average processing times
     * for each operation after running the simulation.
     * Verifies that the average times are correctly calculated.
     */
    @Test
    public void testGetAverageTimes() {
        simulator.runSimulation();

        Map<String, double[]> avgTimes = simulator.getAverageTimes();
        assertNotNull(avgTimes);

        assertTrue(avgTimes.containsKey("CUT"));
        double[] cutTimes = avgTimes.get("CUT");
        assertEquals(10, cutTimes[0], 0.01);
        assertTrue(cutTimes[1] >= 0);

        assertTrue(avgTimes.containsKey("ASSEMBLE"));
        double[] assembleTimes = avgTimes.get("ASSEMBLE");
        assertEquals(5, assembleTimes[0], 0.01);
        assertTrue(assembleTimes[1] >= 0);

        assertTrue(avgTimes.containsKey("PAINT"));
        double[] paintTimes = avgTimes.get("PAINT");
        assertEquals(15, paintTimes[0], 0.01);
        assertTrue(paintTimes[1] >= 0);
    }

    /**
     * Tests the retrieval of flow dependencies between workstations
     * after running the simulation.
     * Verifies the transitions between workstations are correctly represented.
     */
    @Test
    public void testGetFlowDependencies() {
        simulator.runSimulation();

        Map<String, List<Entry<String, Integer>>> flowDependencies = simulator.getFlowDependencies();
        assertNotNull(flowDependencies);

        assertTrue(flowDependencies.containsKey("WS1"));
        List<Entry<String, Integer>> ws1Transitions = flowDependencies.get("WS1");

        boolean transitionFound = ws1Transitions.stream()
                .anyMatch(entry -> entry.getKey().equals("WS2") && entry.getValue() > 0);

        assertTrue(transitionFound);

        assertTrue(flowDependencies.containsKey("WS3"));
        List<Entry<String, Integer>> ws3Transitions = flowDependencies.get("WS3");

        transitionFound = ws3Transitions.stream()
                .anyMatch(entry -> entry.getKey().equals("WS2") && entry.getValue() > 0);

        assertTrue(transitionFound);
    }

    /**
     * Tests the behavior of the Simulator when there are no articles to process.
     * Asserts that an IllegalArgumentException is thrown.
     */
    @Test
    public void testNoArticlesToProcess() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Simulator(new ArrayList<>(), workStations, priority);
        });
    }

    /**
     * Tests the behavior of the Simulator when there are no workstations available.
     * Asserts that an IllegalArgumentException is thrown.
     */
    @Test
    public void testNoWorkStationsAvailable() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Simulator(articles, new ArrayList<>(), priority);
        });
    }

    /**
     * Tests the processing of articles with priority enabled.
     * Verifies that the high-priority article is processed correctly.
     */
    @Test
    public void testPriorityProcessing() {
        priority = true;
        simulator = new Simulator(articles, workStations, priority);
        simulator.runSimulation();

        Article article1 = articles.get(0);
        assertEquals(Priority.HIGH, article1.getPriority());
        assertFalse(article1.hasMoreOperations());
    }

    /**
     * Tests the behavior of the Simulator when workstations are busy.
     * Verifies that all articles are processed correctly despite busy workstations.
     */
    @Test
    public void testQueueWhenStationsAreBusy() {
        articles.add(new Article(3, Priority.NORMAL, List.of("CUT")));
        articles.add(new Article(4, Priority.NORMAL, List.of("CUT")));
        simulator = new Simulator(articles, workStations, priority);

        simulator.runSimulation();
        assertTrue(simulator.areAllQueuesEmpty());

        for (Article article : articles) {
            assertFalse(article.hasMoreOperations());
        }
    }

    /**
     * Tests the average processing time calculation with a high load of articles.
     * Verifies that the average processing times are correctly calculated for each operation.
     */
    @Test
    public void testAverageProcessingTimeWithHighLoad() {
        for (int i = 0; i < 100; i++) {
            articles.add(new Article(i + 3, Priority.NORMAL, List.of("CUT", "PAINT", "ASSEMBLE")));
        }
        simulator = new Simulator(articles, workStations, priority);
        simulator.runSimulation();

        Map<String, double[]> avgTimes = simulator.getAverageTimes();
        assertNotNull(avgTimes);
        assertTrue(avgTimes.get("CUT")[0] > 0);
        assertTrue(avgTimes.get("PAINT")[0] > 0);
        assertTrue(avgTimes.get("ASSEMBLE")[0] > 0);
    }

    /**
     * Tests the status of all queues after running the simulation.
     * Verifies that all queues are empty and all articles have completed their operations.
     */
    @Test
    public void testAreAllQueuesEmptyDuringSimulation() {
        simulator.runSimulation();

        assertTrue(simulator.areAllQueuesEmpty());
        for (Article article : articles) {
            assertFalse(article.hasMoreOperations());
        }
    }
}
