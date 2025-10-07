package pt.ipp.isep.dei.lapr3.project.domain;

import org.junit.jupiter.api.*;
import pt.ipp.isep.dei.lapr3.project.ui.console.utils.Priority;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ArticleTest {

    @Test
    void testArticleInitialization() {
        List<String> operations = Arrays.asList("CUT", "DRILL", "PAINT");
        Article article = new Article(1, Priority.HIGH, operations);

        assertEquals(1, article.getId());
        assertEquals(Priority.HIGH, article.getPriority());
        assertEquals(operations, article.getOperations());
    }

    @Test
    void testGetNextOperation() {
        List<String> operations = Arrays.asList("CUT", "DRILL", "PAINT");
        Article article = new Article(1, Priority.LOW, operations);

        assertEquals("CUT", article.getNextOperation(), "First operation should be 'CUT'");
        article.moveToNextOperation();
        assertEquals("DRILL", article.getNextOperation(), "Second operation should be 'DRILL'");
        article.moveToNextOperation();
        assertEquals("PAINT", article.getNextOperation(), "Third operation should be 'PAINT'");
    }

    @Test
    void testHasMoreOperations() {
        List<String> operations = Arrays.asList("CUT", "DRILL");
        Article article = new Article(1, Priority.NORMAL, operations);

        assertTrue(article.hasMoreOperations(), "Article should have more operations at start");
        article.moveToNextOperation();
        assertTrue(article.hasMoreOperations(), "Article should still have more operations");
        article.moveToNextOperation();
        assertFalse(article.hasMoreOperations(), "Article should not have more operations after finishing");
    }

    @Test
    void testMoveToNextOperationDoesNotExceedList() {
        List<String> operations = Arrays.asList("CUT", "DRILL");
        Article article = new Article(1, Priority.LOW, operations);

        article.moveToNextOperation();
        article.moveToNextOperation();
        article.moveToNextOperation();  // Exceeding the list size should not cause issues

        assertNull(article.getNextOperation(), "There should be no next operation after list end");
    }

    @Test
    void testEmptyOperationsList() {
        Article article = new Article(1, Priority.HIGH, Arrays.asList());

        assertFalse(article.hasMoreOperations(), "Article with no operations should report no more operations");
        assertNull(article.getNextOperation(), "Next operation should be null for an empty operations list");
    }

    @Test
    void testArticleWithSingleOperation() {
        List<String> operations = Arrays.asList("CUT");
        Article article = new Article(1, Priority.NORMAL, operations);

        assertEquals("CUT", article.getNextOperation(), "Single operation should be 'CUT'");
        article.moveToNextOperation();
        assertNull(article.getNextOperation(), "No more operations should be available after the single one");
        assertFalse(article.hasMoreOperations(), "Article should report no more operations");
    }

    @Test
    void testPriorityEffect() {
        List<String> operations = Arrays.asList("CUT", "PAINT");
        Article highPriorityArticle = new Article(1, Priority.HIGH, operations);
        Article lowPriorityArticle = new Article(2, Priority.LOW, operations);

        assertEquals(Priority.HIGH, highPriorityArticle.getPriority());
        assertEquals(Priority.LOW, lowPriorityArticle.getPriority());
    }

    @Test
    void testToStringMethod() {
        List<String> operations = Arrays.asList("CUT", "PAINT");
        Article article = new Article(1, Priority.HIGH, operations);

        String expected = "Article{itemId=1, priority=HIGH, operations=[CUT, PAINT]}";
        assertEquals(expected, article.toString());
    }
}
