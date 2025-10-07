package pt.ipp.isep.dei.lapr3.project.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.lapr3.project.controller.GraphController;
import pt.ipp.isep.dei.lapr3.project.domain.graph.map.MapGraph;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.*;

class BottlenecksTest {

    private CSVLoader loader;
    private List<Activity> activities;
    private ProjectScheduler projectScheduler;
    private ExportProjectSchedule exporter;
    private MapGraph<Activity, Double> graph;
    private Bottlenecks bottlenecks;


    @BeforeEach
    void setUp() throws IOException {
        loader = new CSVLoader();
        loader.mapActivities("data.csv\\activities_small.csv");

        activities = loader.getActivities();

        GraphController controller = new GraphController();
        graph = controller.buildGraph();

        bottlenecks = new Bottlenecks();
    }

    @Test
    void testAnalyzeBottlenecksNotEmptyList() {
        List<Map<String, Object>> bottlenecksList = Bottlenecks.analyzeBottlenecks(activities);

        assertNotNull(bottlenecksList, "A lista de bottlenecks não pode ser null.");
        assertFalse(bottlenecksList.isEmpty(), "A lista de bottlenecks não pode ser vazia.");

        assertEquals(12, bottlenecksList.size(), "O número de bottlenecks deveria ser 11.");
    }

    @Test
    void testAnalyzeBottlenecksWithEmptyList() {
        assertThrows(IllegalArgumentException.class, () -> {
            Bottlenecks.analyzeBottlenecks(new ArrayList<>());
        }, "A lista de atividades não pode ser vazia.");
    }

    @Test
    void testAnalyzeBottlenecksWithNullList() {
        assertThrows(IllegalArgumentException.class, () -> {
            Bottlenecks.analyzeBottlenecks(null);
        }, "A lista de atividades não pode ser null.");
    }

    @Test
    void testCalculatePathAppearances() {
        Activity activity = activities.get(0);  // Escolha uma atividade de acordo com seu grafo
        int pathAppearances = Bottlenecks.calculatePathAppearances(activity, activities);

        assertTrue(pathAppearances >= 0, "O número de aparições do caminho deve ser maior ou igual a zero.");
    }

    @Test
    void testEvaluateBottleneckImpact() {
        String riskLevelHigh = Bottlenecks.evaluateBottleneckImpact(15, 6);
        String riskLevelMedium = Bottlenecks.evaluateBottleneckImpact(2, 3);
        String riskLevelLow = Bottlenecks.evaluateBottleneckImpact(1, 1);

        assertEquals("High Risk", riskLevelHigh);
        assertEquals("Medium Risk", riskLevelMedium);
        assertEquals("Low Risk", riskLevelLow);
    }

    @Test
    void testCompareActivityIds() {
        String id1 = "A1";
        String id2 = "A2";
        int result = Bottlenecks.compareActivityIds(id1, id2);
        assertTrue(result < 0, "A comparação entre A1 e A2 deve retornar um valor negativo.");

        id1 = "A10";
        id2 = "A2";
        result = Bottlenecks.compareActivityIds(id1, id2);
        assertTrue(result > 0, "A comparação entre A10 e A2 deve retornar um valor positivo.");
    }

    @Test
    void testExtractNumericPart() {
        int result = Bottlenecks.extractNumericPart("A10");
        assertEquals(10, result, "O número extraído de 'A10' deve ser 10.");

        result = Bottlenecks.extractNumericPart("Aabc");
        assertEquals(0, result, "O número extraído de 'Aabc' deve ser 0.");
    }

    @Test
    void testAnalyzeBottlenecksWithDifferentDurations() {
        Activity activity1 = new Activity("A1", "Activity 1", 10, "days", 200,  new ArrayList<>());
        Activity activity2 = new Activity("A2", "Activity 2", 20, "days", 300, new ArrayList<>(Arrays.asList("A1")));
        Activity activity3 = new Activity("A3", "Activity 3", 5, "days", 500,  new ArrayList<>(Arrays.asList("A1", "A2")));


        List<Activity> activities = Arrays.asList(activity1, activity2, activity3);

        List<Map<String, Object>> bottlenecksList = Bottlenecks.analyzeBottlenecks(activities);

        assertNotNull(bottlenecksList);
        assertFalse(bottlenecksList.isEmpty());
        assertEquals(3, bottlenecksList.size());
    }

    @Test
    void testCalculatePathAppearancesMultiplePaths() {
        Activity activity1 = new Activity("A1", "Activity 1", 10, "days", 200, new ArrayList<>());
        Activity activity2 = new Activity("A2", "Activity 2", 20, "days", 300, new ArrayList<>(Arrays.asList("A1")));
        Activity activity3 = new Activity("A3", "Activity 3", 5, "days", 500, new ArrayList<>(Arrays.asList("A1", "A2")));
        Activity activity4 = new Activity("A4", "Activity 4", 20, "days", 10000, new ArrayList<>(Arrays.asList("A1", "A2", "A3")));


        List<Activity> activities = Arrays.asList(activity1, activity2, activity3, activity4);

        addDependency(activity2, activity1);
        addDependency(activity3, activity2);
        addDependency(activity4, activity1);

        int pathAppearances = Bottlenecks.calculatePathAppearances(activity1, activities);

        assertTrue(pathAppearances >= 1, "O número de aparições do caminho deve ser maior ou igual a 1.");
    }


    @Test
    void testExtractNumericPartWithDifferentPatterns() {
        int result = Bottlenecks.extractNumericPart("A15");
        assertEquals(15, result, "A parte numérica de 'A15' deve ser 15.");

        result = Bottlenecks.extractNumericPart("B15");
        assertEquals(15, result, "A parte numérica de 'B15' deve ser 15.");

        result = Bottlenecks.extractNumericPart("A1000");
        assertEquals(1000, result, "A parte numérica de 'A1000' deve ser 1000.");

        result = Bottlenecks.extractNumericPart("Aabc");
        assertEquals(0, result, "A parte numérica de 'Aabc' deve ser 0.");
    }

    @Test
    void testCompareActivityIdsWithVariousFormats() {
        String id1 = "A1";
        String id2 = "A10";
        String id3 = "A100";

        int result = Bottlenecks.compareActivityIds(id1, id2);
        assertTrue(result < 0, "A comparação entre A1 e A10 deve retornar valor negativo.");

        result = Bottlenecks.compareActivityIds(id2, id3);
        assertTrue(result < 0, "A comparação entre A10 e A100 deve retornar valor negativo.");
    }

    private void addDependency(Activity dependent, Activity predecessor) {
        if (dependent != null && predecessor != null) {
            List<String> predecessors = dependent.getPredecessors();
            if (!predecessors.contains(predecessor.getId())) {
                predecessors.add(predecessor.getId());
            }
        }
    }

}
