package pt.ipp.isep.dei.lapr3.project.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.lapr3.project.controller.TreeController;
import pt.ipp.isep.dei.lapr3.project.ui.console.SearchOpMaterialUI;
import pt.ipp.isep.dei.lapr3.project.ui.console.UpdateQuantityForMaterialUI;

import static org.junit.jupiter.api.Assertions.*;

public class UpdateQuantityForMaterialTest {
    private UpdateQuantityForMaterialUI updateQuantityForMaterialUI;
    private SearchOpMaterialUI searchOpMaterialUI;
    private TreeController controller;

    @BeforeEach
    public void setup() {

        updateQuantityForMaterialUI = new UpdateQuantityForMaterialUI(controller);

        searchOpMaterialUI = new SearchOpMaterialUI(controller);

        controller = new TreeController();
        controller.createTree();
    }

    @Test
    public void newQuantityTest() {
        Integer id = 1003;

        double newQuantity = 50;

        ProductionNode node = controller.getItemNode(id, false);

        String[] parent1 = controller.getParentItem(node, id, false);

        assertEquals("1.0", parent1[1]); //original quantity

        node.setItemQuantity(newQuantity);

        String[] parent2 = controller.getParentItem(node, id, false);

        assertEquals("50.0", parent2[1]);
    }
}
