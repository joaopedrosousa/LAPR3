package pt.ipp.isep.dei.lapr3.project.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class ProductionTreeTest {

    private ProductionTree productionTree;

    @BeforeEach
    public void setup() {
        CSVLoader loader = new CSVLoader();
        loader.mapItems("items.csv");
        loader.mapOperations("operations.csv");
        loader.mapBOO("boo_v2.csv");

        productionTree = new ProductionTree(loader.getBOOData(), loader.getItems(), loader.getOperations());
    }

    @Test
    public void testTreeCreation_Success() {
        boolean result = productionTree.buildTree();

        assertTrue(result, "The tree should have be built successfully.");
        assertNotNull(productionTree.getNodesOfTree(), "The nodes of the tree should not be null.");
        assertFalse(productionTree.getNodesOfTree().isEmpty(), "The nodes of the tree should not be empty.");
    }

    @Test
    public void testGetNodeByOperationID() {
        productionTree.buildTree();

        ProductionNode node = productionTree.getNodeByOperationID(15);

        assertNotNull(node, "The node with operation ID 15 should exist.");
        assertEquals(15, node.getOperationID(), "The retrieved node should have operation ID 1.");
    }


    @Test
    public void testPrintTree() {
        productionTree.buildTree();

        productionTree.printTree();
        String treeLog = productionTree.getTreeLog();

        assertNotNull(treeLog, "The tree log should not be null.");
        assertFalse(treeLog.isEmpty(), "The tree log should not be empty.");
    }

    @Test
    public void testGetCriticalPath() {
        productionTree.buildTree();

        List<ProductionNode> criticalPath = productionTree.getCriticalPath();

        assertNotNull(criticalPath, "The critical path should not be null.");
        assertFalse(criticalPath.isEmpty(), "The critical path should not be empty.");
        assertTrue(
                criticalPath.get(0).getHeigthInTree() >= criticalPath.get(criticalPath.size() - 1).getHeigthInTree(),
                "The critical path should be sorted by height in descending order."
        );
    }

    @Test
    public void testCalculateNodeTotals() {
        productionTree.buildTree();

        Map<String, Double> totals = new HashMap<>();
        ProductionNode rootNode = productionTree.getNodesOfTree().get(0);
        double totalMaterials = productionTree.calculateNodeTotals(rootNode, totals);

        assertTrue(totalMaterials > 0, "The total materials should be greater than zero.");
        assertFalse(totals.isEmpty(), "The totals map should not be empty.");
        assertTrue(totals.values().stream().allMatch(value -> value > 0),
                "All values in the totals map should be greater than zero.");
    }

    @Test
    public void testCalculateTotalMaterialsAndOperations() {
        productionTree.buildTree();

        Map<String, Double> totals = productionTree.calculateTotalMaterialsAndOperations();

        assertNotNull(totals, "The totals map should not be null.");
        assertFalse(totals.isEmpty(), "The totals map should not be empty.");
        assertTrue(totals.containsKey("Total Materials"), "The totals map should contain the key 'Total Materials'.");
        assertTrue(totals.get("Total Materials") > 0, "The total materials value should be greater than zero.");
    }
    
}
