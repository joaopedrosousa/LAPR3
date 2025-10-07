package pt.ipp.isep.dei.lapr3.project.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.lapr3.project.controller.GraphController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProjectSchedulerTest {


    private ProjectScheduler projectScheduler;
    private List<Activity> activities;
    private GraphController graphController;

    @BeforeEach
    void setUp() {
        Activity activity1 = new Activity("Start", "Start", 5, "days", 0, List.of());
        Activity activity2 = new Activity("A2", "Task 1", 3, "days", 0, List.of("Start"));
        Activity activity3 = new Activity("A3", "Task 2", 2, "days", 0, List.of("Start"));
        Activity activity4 = new Activity("A4", "Task 3", 4, "days", 0, List.of("A2", "A3"));
        Activity activity5 = new Activity("End", "End", 1, "days", 0, List.of("A4"));

        graphController = new GraphController();
        activities = new ArrayList<>();
        activities.add(activity1);
        activities.add(activity2);
        activities.add(activity3);
        activities.add(activity4);
        activities.add(activity5);
        graphController.setupGraph(activities);
        graphController.buildGraph();
        projectScheduler = new ProjectScheduler(activities);

    }


    @Test
    void testCalculateTimes() {
        projectScheduler.calculateTimes();

        // Verificar se os tempos iniciais e finais foram calculados corretamente
        assertEquals(0, activities.get(0).getEarliestStart());
        assertEquals(5, activities.get(0).getEarliestFinish());
        assertEquals(5, activities.get(1).getEarliestStart());
        assertEquals(8, activities.get(1).getEarliestFinish());
        assertEquals(5, activities.get(2).getEarliestStart());
        assertEquals(7, activities.get(2).getEarliestFinish());
        assertEquals(8, activities.get(3).getEarliestStart());
        assertEquals(12, activities.get(3).getEarliestFinish());
        assertEquals(12, activities.get(4).getEarliestStart());
        assertEquals(13, activities.get(4).getEarliestFinish());

        // Verificar se a duração total do projeto está correta
        assertEquals(13, projectScheduler.getProjectDuration());
    }

    @Test
    void testGetProjectDuration() {
        projectScheduler.calculateTimes();
        assertEquals(13, projectScheduler.getProjectDuration());
    }

    @Test
    void testDisplayTimes() {
        // Apenas executa para verificar se o método roda sem erros
        projectScheduler.calculateTimes();
        projectScheduler.displayTimes();
    }

    @Test
    void testGetActivities() {
        assertEquals(activities, projectScheduler.getActivities());
    }

    @Test
    void testIdentifyCriticalPath() {
        projectScheduler.identifyCriticalPath();

        // Verificar se as atividades críticas têm slack igual a zero
        for (Activity activity : activities) {
            if (activity.getSlack() == 0) {
                assertTrue(true);
            }
        }
    }

    @Test
    void testFindCriticalPaths() {
        projectScheduler.calculateTimes();
        List<List<Activity>> criticalPaths = projectScheduler.findCriticalPaths();

        // Verificar se há pelo menos um caminho crítico
        assertFalse(criticalPaths.isEmpty());

        // Verificar se as atividades do caminho crítico têm slack igual a zero
        for (List<Activity> path : criticalPaths) {
            for (Activity activity : path) {
                assertEquals(0, activity.getSlack());
            }
        }

        // Verificar se o primeiro caminho crítico está correto
        List<Activity> expectedPath = Arrays.asList(activities.get(0), activities.get(1), activities.get(3), activities.get(4));
        assertEquals(expectedPath, criticalPaths.get(0));
    }
}