package pt.ipp.isep.dei.lapr3.project.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.lapr3.project.controller.TreeController;
import pt.ipp.isep.dei.lapr3.project.ui.console.SearchOpMaterialUI;

import static org.junit.jupiter.api.Assertions.*;

public class SearchOpMaterialTest {
    private SearchOpMaterialUI searchOpMaterialUI;
    private TreeController controller;
    private ProductionTree productionTree;

    @BeforeEach
    public void setup() {

        searchOpMaterialUI = new SearchOpMaterialUI(controller);

        controller = new TreeController();
        controller.createTree();
    }

    @Test
    void testIsRawMaterial() {
        Integer rawMaterialId = 1005; // raw material ID
        assertTrue(controller.isRawMaterial(rawMaterialId));
    }

    @Test
    void testIsNotRawMaterial() {
        Integer invalidId = 1003; // not raw material
        assertFalse(controller.isRawMaterial(invalidId));
    }

    @Test
    void returnCorrectItemInfoTest() {
        Integer id = 1005;
        boolean rawMaterial = controller.isRawMaterial(id);
        ProductionNode node = controller.getItemNode(id, rawMaterial);
        String[] parent = controller.getParentItem(node, id, rawMaterial);

        assertEquals("assemble bench ", parent[0]); // parent operation description
        assertEquals("bolt M6", controller.getItemName(id)); //item name
        assertEquals("12.0", parent[1]); //quantity

    }

    @Test
    void returnCorrectOperationInfoTest() {
        Integer id = 13;
        ProductionNode node = controller.getOperationNode(id);
        String parentName = controller.getParentOperation(node);

        assertEquals("cut bench seat", controller.getOperationDescriptionByID(id)); //operation description
        assertEquals("polish bench seat ", parentName); // parent operation description

    }
}
