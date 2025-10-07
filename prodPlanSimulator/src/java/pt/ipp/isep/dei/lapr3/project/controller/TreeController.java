package pt.ipp.isep.dei.lapr3.project.controller;

import pt.ipp.isep.dei.lapr3.project.domain.*;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Controller responsible for managing the creation and handling of a production tree.
 * It interacts with the CSVLoader to load input data and constructs a production tree.
 * Logs the process and any encountered issues for further analysis or debugging.
 */
public class TreeController {
    private ProductionTree productionTree;
    private final StringBuilder outputLog;
    private Map<Integer, Article> items;

    /**
     * Constructs a new TreeController instance and initializes the log.
     */
    public TreeController() {
        this.outputLog = new StringBuilder();
    }

    /**
     * Prepares the production tree by loading necessary data from CSV files.
     * The data includes items, operations, and the Bill of Operations (BOO).
     * <p>
     * Complexity:</b> O(n), where n is the total number of rows processed from all CSV files.</p>
     */
    public void setupTree() {
        if (productionTree == null) {
            CSVLoader loader = new CSVLoader();

            loader.mapItems("data.csv\\items.csv");
            loader.mapBOO("data.csv\\boo_v2.csv");
            loader.mapOperations("data.csv\\operations.csv");

            List<String[]> booData = loader.getBOOData();
            List<Operation> operations = loader.getOperations();
            items = loader.getItems();

            productionTree = new ProductionTree(booData, items, operations);
        }
    }

    /**
     * Creates the production tree by loading the data and building the structure.
     * Logs the process, including success or any encountered errors.
     *
     * @return {@code true} if the tree is successfully created, {@code false} otherwise. <p><b>Complexity:</b> O(n + m), where n is the number of nodes in the tree and m is the number of relationships defined.</p>
     */
    public boolean createTree() {
        try {
            setupTree();
            boolean operationSuccess = productionTree.buildTree();

            if (operationSuccess) {
                productionTree.printTree();
                outputLog.append(productionTree.getTreeLog());
            }
            return operationSuccess;
        } catch (Exception e) {
            outputLog.append(e.getMessage()).append("\n");
            return false;
        }
    }

    /**
     * Exports the production tree to a Graphviz DOT file and renders it as an image.
     *
     * @param dotFilePath   Path to save the DOT file.
     * @param imageFilePath Path to save the rendered image file.
     * @return {@code true} if the export was successful, {@code false} otherwise. <p><b>Complexity:</b> O(n), where n is the number of nodes in the production tree.</p>
     */
    public boolean exportTreeToGraphviz(String dotFilePath, String imageFilePath) {
        if (productionTree == null) {
            outputLog.append("Error: Production tree not created. Cannot export.\n");
            return false;
        }

        try {
            ExportBOO exporter = new ExportBOO(productionTree);
            exporter.exportToFile(dotFilePath, imageFilePath);
            outputLog.append("Production tree successfully exported.\n");
            outputLog.append("DOT file: ").append(dotFilePath).append("\n");
            outputLog.append("Image file: ").append(imageFilePath).append("\n");
            return true;
        } catch (IOException e) {
            outputLog.append("Error exporting production tree: ").append(e.getMessage()).append("\n");
            return false;
        }
    }

    /**
     * Retrieves the production tree instance.
     *
     * @return The production tree. <p><b>Complexity:</b> O(1), as it simply returns a reference to the tree.</p>
     */
    public ProductionTree getProductionTree() {
        return productionTree;
    }

    /**
     * Retrieves the log of operations performed by the controller.
     *
     * @return A string representation of the log. <p><b>Complexity:</b> O(n), where n is the number of entries in the log.</p>
     */
    public String getTreeLog() {
        getProductionTree().cleanLog(); //updates the tree - for new item quantities
        outputLog.setLength(0);
        getProductionTree().printTree();
        outputLog.append(productionTree.getTreeLog());
        return outputLog.toString();
    }

    /**
     * Checks if a given item is a raw material in the production tree.
     *
     * @param itemID the ID of the item to check
     * @return {@code true} if the item is a raw material, {@code false} otherwise <p><b>Complexity:</b> O(1), as it involves a single lookup in a HashMap.</p>
     */
    public boolean isRawMaterial(Integer itemID) {
        return getProductionTree().getRawMaterials().containsKey(itemID);
    }

    /**
     * Retrieves the production node for a given item ID.
     *
     * @param itemID      the ID of the item to retrieve
     * @param rawMaterial {@code true} if the item is a raw material, {@code false} if it is a processed material
     * @return the {@link ProductionNode} associated with the item ID, or {@code null} if the item is not found <p><b>Complexity:</b> O(1), as it involves a single lookup in a HashMap.</p>
     */
    public ProductionNode getItemNode(Integer itemID, boolean rawMaterial) {
        if (rawMaterial) {
            return getProductionTree().getRawMaterials().get(itemID);
        }
        return getProductionTree().getMaterials().get(itemID);
    }

    /**
     * Retrieves the production node associated with a specific operation ID.
     *
     * @param selectedOpertationID the ID of the operation to retrieve
     * @return the {@link ProductionNode} corresponding to the specified operation ID,         or {@code null} if the operation ID is not found <p><b>Complexity:</b> O(1), as it involves a single lookup in a HashMap.</p>
     */
    public ProductionNode getOperationNode(Integer selectedOpertationID) {
        return getProductionTree().getOperationNodeID().get(selectedOpertationID);
    }

    /**
     * Retrieves information about the parent item or operation of a given production node.
     *
     * @param node           the {@link ProductionNode} for which the parent information is retrieved
     * @param selectedItemID the ID of the selected item within the node
     * @param rawMaterial    {@code true} if the selected item is a raw material, {@code false} otherwise
     * @return a {@code String[]} array where:         - the first element represents the parent operation or item name,         - the second element represents the quantity of the item or material <p><b>Complexity:</b> O(n), where n is the number of nodes at the parent level in the tree.</p>
     */
    public String[] getParentItem(ProductionNode node, Integer selectedItemID, boolean rawMaterial) {
        String[] parent = new String[2];

        if (rawMaterial) {
            parent[0] = getParentOperation(node);
            parent[1] = String.valueOf(node.getMaterialMap().get(selectedItemID));
            return parent;
        }

        parent[0] = getParentOperation(node);
        parent[1] = String.valueOf(node.getItemQuantity());

        return parent;
    }

    /**
     * Retrieves the name of an item based on its ID.
     *
     * @param itemID the ID of the item whose name is to be retrieved
     * @return the name of the item as a {@code String}, or {@code null} if the item is not found <p><b>Complexity:</b> O(1), as it involves a single lookup in a HashMap.</p>
     */
    public String getItemName(Integer itemID) {
        return getProductionTree().getItems().get(itemID).getItemName();
    }

    /**
     * Generates a list of items or operations for search purposes.
     *
     * @param itemOrOperation {@code true} to retrieve a list of items, {@code false} to retrieve a list of operations
     * @return a {@code Map<Integer, String>} where:         - the key is the ID of the item or operation,         - the value is the name of the item or the description of the operation <p><b>Complexity:</b> O(n), where n is the total number of items or operations in the production tree.</p>
     */
    public Map<Integer, String> showListForSearch(boolean itemOrOperation) {
        Map<Integer, String> map = new HashMap<>();

        if(itemOrOperation) {
            for (Article item : getProductionTree().getItems().values()) {
                map.put(item.getId(), item.getItemName());
            }
            return map;
        }

        for (Operation operation : getProductionTree().getOperations()) {
            map.put(operation.getOperationID(), operation.getDescription());
        }
        return map;
    }

    /**
     * Retrieves the description of the parent operation for a given production node.
     *
     * @param node the {@link ProductionNode} whose parent operation is to be determined
     * @return the description of the parent operation as a {@code String}, or {@code null} if no parent operation is found <p><b>Complexity:</b> O(h), where h is the number of nodes at the parent height level.</p>
     */
    public String getParentOperation(ProductionNode node) {
        int height = node.getHeigthInTree();

        if (height != 0) {
            List<ProductionNode> nodesByHeight = getProductionTree().getHeightMap().get(node.getHeigthInTree() - 1);
            for (ProductionNode nodeInList : nodesByHeight) {
                if (nodeInList.getOperationMap().containsKey(node.getOperationID())) {
                    return getOperationDescriptionByID(nodeInList.getOperationID());
                }
            }
        }
        return null;
    }

    /**
     * Retrieves the description of an operation based on its ID.
     *
     * @param operationID the ID of the operation whose description is to be retrieved
     * @return the description of the operation as a {@code String}
     * @throws IllegalArgumentException if no operation with the specified ID is found <p><b>Complexity:</b> O(n), where n is the number of operations in the production tree.</p>
     */
    public String getOperationDescriptionByID(Integer operationID) {
        Operation operation = getProductionTree().getOperations().stream()
                .filter(op -> op.getOperationID() == operationID)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Operation ID not found."));
        return operation.getDescription();
    }

    /**
     * Determines whether the given ID corresponds to an item in the production tree.
     *
     * @param id the ID to check
     * @return {@code true} if the ID corresponds to an item, {@code false} otherwise <p><b>Complexity:</b> O(1), as it involves a single lookup in a HashMap.</p>
     */
    public boolean isItemOrOperation(Integer id){
        return getProductionTree().getItems().containsKey(id);
    }

    /**
     * Get materials string.
     *
     * @return the string <p><b>Complexity:</b> O(n), where n is the total number of items in the production tree.</p>
     */
    public String getMaterials() {
        Map<String, Double> totals = productionTree.calculateTotalMaterialsAndOperations();
        double totalMaterials = totals.getOrDefault("Total Materials", 0.0); // Obter apenas o total geral

        String formattedTotalMaterials = String.format("%.3f", totalMaterials);

        // Gera o layout da tabela com bordas bonitas
        StringBuilder boxBuilder = new StringBuilder();
        boxBuilder.append("\n╔════════════════════════════════════════╗\n");
        boxBuilder.append("║           MATERIALS SUMMARY            ║\n");
        boxBuilder.append("╠════════════════════════════════════════╣\n");
        boxBuilder.append(String.format("║ %-20s │ %-15s ║%n", "Total Materials", formattedTotalMaterials));
        boxBuilder.append("╚════════════════════════════════════════╝");

        // Retorna a string formatada
        return boxBuilder.toString();
    }

    /**
     * Displays the critical path operations in order of importance (by depth).
     *
     * <p><b>Complexity:</b> O(n), where n is the total number of operations in the critical path.</p>
     */
    public void displayCriticalPath() {
        if (productionTree == null) {
            outputLog.append("Error: Production tree not created. Cannot display critical path.\n");
            System.out.println("Production tree not created. Please create the tree first.");
            return;
        }

        System.out.println("\n--- Critical Path Operations ---");
        productionTree.displayCriticalPath();
    }

    /**
     * Retrieves the critical path operations for further processing or display.
     *
     * @return A map of operation details sorted by their importance (depth). <p><b>Complexity:</b> O(n log n), where n is the number of operations in the critical path. Sorting is performed based on depth.</p>
     */
    public Map<Integer, String> getCriticalPathOperations() {
        if (productionTree == null) {
            outputLog.append("Error: Production tree not created. Cannot retrieve critical path.\n");
            return new HashMap<>();
        }

        // Fetch critical path operations and return a formatted map of details
        return productionTree.getCriticalPath().stream()
                .sorted(Comparator.comparingInt(ProductionNode::getHeigthInTree).reversed())
                .collect(Collectors.toMap(
                        ProductionNode::getOperationID,
                        node -> String.format("Item: %s, Depth: %d",
                                productionTree.getItemName(node.getItemID()),
                                node.getHeigthInTree()),
                        (e1, e2) -> e1, // Handle duplicate keys
                        HashMap::new
                ));
    }

    /**
     * Exports the production tree as a DOT file and an image file.
     *
     * @param dotFilePath   the path where the DOT file will be saved
     * @param imageFilePath the path where the image file will be saved
     * @return {@code true} if the export is successful, {@code false} otherwise <p><b>Complexity:</b> O(n), where n is the number of nodes in the production tree.</p>
     */
    public boolean exportBOM(String dotFilePath, String imageFilePath) {
        if (productionTree == null) {
            outputLog.append("Error: Production tree not created. Cannot export.\n");
            return false;
        }

        try {
            ExportBOM exporter = new ExportBOM(productionTree);
            exporter.exportToFile(dotFilePath, imageFilePath);
            outputLog.append("Production tree successfully exported.\n");
            outputLog.append("DOT file: ").append(dotFilePath).append("\n");
            outputLog.append("Image file: ").append(imageFilePath).append("\n");
            return true;
        } catch (IOException e) {
            outputLog.append("Error exporting production tree: ").append(e.getMessage()).append("\n");
            return false;
        }
    }

    /**
     * Gets new articles.
     *
     * @return the new articles
     */
    public List<Article> getNewArticles() {
        List<Article> newArticles = new ArrayList<>(items.values());

        return newArticles;
    }
}


