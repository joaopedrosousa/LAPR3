package pt.ipp.isep.dei.lapr3.project.domain;

import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.lapr3.project.ui.console.utils.Priority;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {

    @Test
    public void testProductCreationWithValidData() {
        Product product = new Product(1, Priority.HIGH, "Laptop", "Electronics", "High performance laptop", Arrays.asList("Assemble", "Test"));

        assertEquals(Priority.HIGH, product.getPriority());
        assertEquals("Laptop", product.getName());
        assertEquals("Electronics", product.getCategory());
        assertEquals("High performance laptop", product.getDescription());
        assertEquals(Arrays.asList("Assemble", "Test"), product.getOperations());
    }

    @Test
    public void testProductCreationWithNullName() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Product(2, Priority.LOW, null, "Electronics", "Good quality laptop",  Arrays.asList("Assemble", "Test"));
        });
        assertEquals("Name cannot be null or empty", exception.getMessage());
    }

    @Test
    public void testProductCreationWithEmptyCategory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Product(3, Priority.NORMAL, "Monitor", "", "4K resolution monitor",  Arrays.asList("Inspect", "Pack"));
        });
        assertEquals("Category cannot be null or empty", exception.getMessage());
    }

    @Test
    public void testProductCreationWithNullDescription() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Product(4, Priority.HIGH, "Smartphone", "Electronics", null,  Arrays.asList("Charge", "Test"));
        });
        assertEquals("Description cannot be null", exception.getMessage());
    }


    @Test
    public void testSetNameWithNullValue() {
        Product product = new Product(6, Priority.NORMAL, "Headphones", "Electronics", "Noise-cancelling headphones",  Arrays.asList("Test", "Pack"));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            product.setName(null);
        });
        assertEquals("Name cannot be null or empty", exception.getMessage());
    }

    @Test
    public void testSetCategoryWithEmptyValue() {
        Product product = new Product(7, Priority.HIGH, "Keyboard", "Electronics", "Mechanical keyboard",  Arrays.asList("Test", "Pack"));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            product.setCategory("");
        });
        assertEquals("Category cannot be null or empty", exception.getMessage());
    }

    @Test
    public void testSetDescriptionWithNullValue() {
        Product product = new Product(8, Priority.LOW, "Monitor", "Electronics", "Full HD monitor",  Arrays.asList("Inspect", "Pack"));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            product.setDescription(null);
        });
        assertEquals("Description cannot be null", exception.getMessage());
    }




    @Test
    public void testGetOperationsReturnsList() {
        List<String> operations = Arrays.asList("Assemble", "Test");
        Product product = new Product(11, Priority.HIGH, "Laptop", "Electronics", "High performance laptop", operations);

        assertEquals(operations, product.getOperations());
    }
}
