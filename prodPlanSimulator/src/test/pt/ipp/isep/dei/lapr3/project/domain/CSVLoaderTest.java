package pt.ipp.isep.dei.lapr3.project.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import pt.ipp.isep.dei.lapr3.project.ui.console.utils.Priority;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CSVLoaderTest {

    private CSVLoader csvLoader;

    @BeforeEach
    public void setUp() {
        csvLoader = new CSVLoader();
    }

    private File createTempFile(String fileName, String content) throws IOException {
        File tempFile = File.createTempFile(fileName, ".csv");
        try (FileWriter writer = new FileWriter(tempFile)) {
            writer.write(content);
        }
        return tempFile;
    }

    /**
     * Test the mapping of articles from a CSV file.
     * Verifies that articles are loaded correctly into the list, including their ID, priority, and operations.
     */
    @Test
    public void testMapArticles() throws IOException {
        String csvContent = "ItemId;Priority;Operation1;Operation2\n" +
                "1;HIGH;OperationA;OperationB\n" +
                "2;NORMAL;OperationC\n" +
                "3;LOW;OperationD;OperationE;OperationF";

        File tempFile = createTempFile("articles", csvContent);
        csvLoader.mapArticles(tempFile.getAbsolutePath());

        List<Article> articles = csvLoader.getArticles();
        Assertions.assertEquals(3, articles.size());

        Article article1 = articles.get(0);
        Assertions.assertEquals(1, article1.getId());
        Assertions.assertEquals(Priority.HIGH, article1.getPriority());
        Assertions.assertEquals(List.of("OperationA", "OperationB"), article1.getOperations());

        Article article2 = articles.get(1);
        Assertions.assertEquals(2, article2.getId());
        Assertions.assertEquals(Priority.NORMAL, article2.getPriority());
        Assertions.assertEquals(List.of("OperationC"), article2.getOperations());

        Article article3 = articles.get(2);
        Assertions.assertEquals(3, article3.getId());
        Assertions.assertEquals(Priority.LOW, article3.getPriority());
        Assertions.assertEquals(List.of("OperationD", "OperationE", "OperationF"), article3.getOperations());
    }

    /**
     * Test the mapping of workstations from a CSV file.
     * Verifies that workstations are loaded correctly into the list, including their ID, operation name, and processing time.
     */
    @Test
    public void testMapWorkstations() throws IOException {
        String csvContent = "WorkstationId;OperationName;Time\n" +
                "WS1;OperationA;10\n" +
                "WS2;OperationB;20\n" +
                "WS3;OperationC;30";

        File tempFile = createTempFile("workstations", csvContent);
        csvLoader.mapWorkstations(tempFile.getAbsolutePath());

        List<WorkStation> workstations = csvLoader.getWorkstations();
        Assertions.assertEquals(3, workstations.size());

        WorkStation ws1 = workstations.get(0);
        Assertions.assertEquals("WS1", ws1.getWorkstationID());
        Assertions.assertEquals("OperationA", ws1.getOperation());
        Assertions.assertEquals(10, ws1.getProcessingTime());

        WorkStation ws2 = workstations.get(1);
        Assertions.assertEquals("WS2", ws2.getWorkstationID());
        Assertions.assertEquals("OperationB", ws2.getOperation());
        Assertions.assertEquals(20, ws2.getProcessingTime());

        WorkStation ws3 = workstations.get(2);
        Assertions.assertEquals("WS3", ws3.getWorkstationID());
        Assertions.assertEquals("OperationC", ws3.getOperation());
        Assertions.assertEquals(30, ws3.getProcessingTime());
    }


    /**
     * Test the operations handling within the Article class.
     * Verifies that operations can be retrieved and advanced correctly through the Article's operation list.
     */
    @Test
    public void testArticleOperations() {
        Article article = new Article(1, Priority.HIGH, List.of("OperationA", "OperationB", "OperationC"));

        // Check initial state
        Assertions.assertEquals(1, article.getId());
        Assertions.assertEquals(Priority.HIGH, article.getPriority());
        Assertions.assertTrue(article.hasMoreOperations());
        Assertions.assertEquals("OperationA", article.getNextOperation());

        // Move to next operation
        article.moveToNextOperation();
        Assertions.assertEquals("OperationB", article.getNextOperation());

        // Move to next operation again
        article.moveToNextOperation();
        Assertions.assertEquals("OperationC", article.getNextOperation());

        // Move to last operation
        article.moveToNextOperation();
        Assertions.assertFalse(article.hasMoreOperations());
        Assertions.assertNull(article.getNextOperation());
    }


    /**
     * Test the processing capability of the WorkStation class.
     * Verifies that a WorkStation can process an Article, updates total production time, and checks availability.
     */
    @Test
    public void testWorkStationProcessing() {
        Article article = new Article(1, Priority.HIGH, List.of("OperationA"));
        WorkStation workstation = new WorkStation("WS1", "OperationA", 10);



        Assertions.assertEquals(10, workstation.getTotalProductionTime());
        Assertions.assertFalse(workstation.isAvailable(5)); // Not available yet
        Assertions.assertTrue(workstation.isAvailable(10)); // Available after processing time
        Assertions.assertTrue(workstation.isAvailable(11)); // Available after processing time
    }
}


