package pt.ipp.isep.dei.lapr3.project.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ComponentTest {

    @Test
    public void testComponentCreation() {
        Component component = new Component(1, "Motor", 101);

        assertEquals(1, component.getComponentID());
        assertEquals("Motor", component.getName());
        assertEquals(101, component.getType());
    }

    @Test
    public void testSettersAndGetters() {
        Component component = new Component(1, "Motor", 101);

        component.setComponentID(2);
        component.setName("Rotor");
        component.setType(102);

        assertEquals(2, component.getComponentID());
        assertEquals("Rotor", component.getName());
        assertEquals(102, component.getType());
    }

    @Test
    public void testInvalidComponentID() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Component(0, "Motor", 101);
        });
        assertEquals("Component ID must be greater than zero.", exception.getMessage());
    }

    @Test
    public void testInvalidName() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Component(1, null, 101);
        });
        assertEquals("Name cannot be null or empty.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            new Component(1, "", 101);
        });
        assertEquals("Name cannot be null or empty.", exception.getMessage());
    }

    @Test
    public void testInvalidType() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Component(1, "Motor", 0);
        });
        assertEquals("Type must be greater than zero.", exception.getMessage());
    }

    @Test
    public void testMultipleComponentCreation() {
        Component[] components = new Component[3];
        components[0] = new Component(1, "Motor", 101);
        components[1] = new Component(2, "Gear", 102);
        components[2] = new Component(3, "Belt", 103);

        // Verifica a criação em massa
        assertEquals(1, components[0].getComponentID());
        assertEquals("Motor", components[0].getName());

        assertEquals(2, components[1].getComponentID());
        assertEquals("Gear", components[1].getName());

        assertEquals(3, components[2].getComponentID());
        assertEquals("Belt", components[2].getName());
    }
}
