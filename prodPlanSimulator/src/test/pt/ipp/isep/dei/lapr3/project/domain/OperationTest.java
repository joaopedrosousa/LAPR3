package pt.ipp.isep.dei.lapr3.project.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OperationTest {

    @Test
    public void testConstructor() {
        Operation operation = new Operation(1, "Assembly", "First step of assembly", 101);
        assertEquals(1, operation.getOperationID());
        assertEquals("Assembly", operation.getType());
        assertEquals("First step of assembly", operation.getDescription());
    }

    @Test
    public void testSetOperationID() {
        Operation operation = new Operation(1, "Assembly", "First step of assembly", 101);
        operation.setOperationID(2);
        assertEquals(2, operation.getOperationID());
    }

    @Test
    public void testSetType() {
        Operation operation = new Operation(1, "Assembly", "First step of assembly", 101);
        operation.setType("Polishing");
        assertEquals("Polishing", operation.getType());
    }

    @Test
    public void testSetDescription() {
        Operation operation = new Operation(1, "Assembly", "First step of assembly", 101);
        operation.setDescription("Polishing step");
        assertEquals("Polishing step", operation.getDescription());
    }


    // Cenários negativos
    @Test
    public void testInvalidOperationID() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Operation(0, "Assembly", "First step", 101); // Operation ID deve ser maior que zero
        });
        assertEquals("Operation ID must be greater than zero.", exception.getMessage());
    }

    @Test
    public void testInvalidType() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Operation(1, null, "First step", 101); // Tipo não pode ser nulo
        });
        assertEquals("Type cannot be null or empty.", exception.getMessage());
    }

    @Test
    public void testInvalidDescription() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Operation(1, "Assembly", "", 101); // Descrição não pode ser vazia
        });
        assertEquals("Description cannot be null or empty.", exception.getMessage());
    }


}
