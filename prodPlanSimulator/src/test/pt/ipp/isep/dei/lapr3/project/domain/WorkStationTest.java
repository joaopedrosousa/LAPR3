package pt.ipp.isep.dei.lapr3.project.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.lapr3.project.domain.Article;
import pt.ipp.isep.dei.lapr3.project.domain.WorkStation;

import static org.junit.jupiter.api.Assertions.*;

public class WorkStationTest {

    private WorkStation workStation;

    @BeforeEach
    public void setUp() {
        workStation = new WorkStation("ws1", "CUT", 30);
    }

    @Test
    public void testWorkStationInitialization() {
        assertEquals("ws1", workStation.getWorkstationID());
        assertEquals("CUT", workStation.getOperation());
        assertEquals(30, workStation.getProcessingTime());
        assertTrue(workStation.isAvailable(0));
    }

    @Test
    public void testProcessArticle() {
        Article article = new Article(1, null, null);

        //workStation.processArticle(article, 0);

        assertFalse(workStation.isAvailable(0));
        assertTrue(workStation.isAvailable(31));
    }

    @Test
    public void testIsAvailable() {
        assertTrue(workStation.isAvailable(0));

        Article article = new Article(1, null, null);
        //workStation.processArticle(article, 0);

        assertFalse(workStation.isAvailable(15));

        assertTrue(workStation.isAvailable(31));
    }
}
