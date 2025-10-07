package pt.ipp.isep.dei.lapr3.project.domain;
import pt.ipp.isep.dei.lapr3.project.ui.console.utils.Priority;

import java.util.Scanner;
import java.util.*;



import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a production tree, a hierarchical structure that maps operations, materials,
 * and items required for a manufacturing process.
 * The class provides methods to build, log, and traverse the production tree.
 */
public class ProductionTree {
    private final List<String[]> booData;
    private final Map<Integer, Article> items;
    private final List<Operation> operations;

    private final Map<Integer, List<ProductionNode>> heightMap;
    private final List<ProductionNode> nodesOfTree;
    private int treeHeight = 0;

    private final Map<Integer, ProductionNode> materials;
    private final Map<Integer, ProductionNode> rawMaterials;
    private final Map<Integer, ProductionNode> operationNodeID;

    private final StringBuilder treeLog;

    /**
     * Constructs a ProductionTree instance using the provided data.
     *
     * @param booData    List of BOO data representing the tree structure.
     * @param items      Map of item IDs to their corresponding articles.
     * @param operations List of operations to be performed. Complexity: O(1) - Basic initialization of fields.
     */
    public ProductionTree(List<String[]> booData, Map<Integer, Article> items, List<Operation> operations) {
        this.booData = booData;
        this.items = items;
        nodesOfTree = new ArrayList<>();
        this.operations = operations;
        heightMap = new HashMap<>();
        materials = new HashMap<>();
        rawMaterials = new HashMap<>();
        operationNodeID = new HashMap<>();
        this.treeLog = new StringBuilder();
    }

    /**
     * Builds the production tree from the BOO data.
     * Processes the data to create nodes, map operations, and establish material dependencies.
     *
     * @return {@code true} if the tree was successfully built, {@code false} otherwise. Complexity: O(n * m) - n is the number of records in the file, m is the number of operations/materials per record.
     */
    public boolean buildTree() {
        try {
            List<String[]> readInformation = booData;
            if (readInformation.isEmpty()) {
                return false;
            }

            for (int i = 0; i < readInformation.size(); i += 3) {
                String[] firstThreeValues = readInformation.get(i);
                String[] operationsArray = readInformation.get(i + 1);
                String[] materialsArray = readInformation.get(i + 2);

                int operationId = Integer.parseInt(firstThreeValues[0]);
                int itemId = Integer.parseInt(firstThreeValues[1]);
                double quantity = Double.parseDouble(firstThreeValues[2]);

                associateQuantityToItem(itemId, quantity);

                Map<Integer, Float> operationMap = new HashMap<>();

                for (int j = 1; j < operationsArray.length; j += 2) {
                    operationMap.put(Integer.parseInt(operationsArray[j]), Float.parseFloat(operationsArray[j + 1].replace(",",".")));
                }

                ProductionNode node = new ProductionNode(operationId, itemId, quantity, operationMap, null);

                Map<Integer, Float> materialMap = new HashMap<>();

                for (int j = 1; j < materialsArray.length; j += 2) {
                    Integer newId = Integer.parseInt(materialsArray[j]);
                    float newQuantity = Float.parseFloat(materialsArray[j + 1].replace(",","."));
                    materialMap.put(newId, newQuantity);
                    rawMaterials.put(newId, node);
                    associateQuantityToItem(newId, newQuantity);

                }

                node.setMaterialMap(materialMap);
                nodesOfTree.add(node);
                operationNodeID.put(operationId, node);
                materials.put(itemId, node);

            }
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("error creating tree!");
        }
        fillTreeHeight(nodesOfTree.get(0), 0);
        return true;
    }

    /**
     * Associates a quantity to a specific item in the items map.
     *
     * @param itemID   The ID of the item.
     * @param quantity The quantity to associate.
     *
     * Complexity: O(1) - constant-time map access.
     */
    private void associateQuantityToItem(int itemID, double quantity) {
        items.get(itemID).setQuantity(quantity);
    }

    /**
     * Recursively calculates and assigns the height of each node in the tree.
     *
     * @param node   The current node.
     * @param height The height of the current node.
     *
     * Complexity: O(n) - Processes each node exactly once.
     */
    private void fillTreeHeight(ProductionNode node, int height) {
        if (node == null) {
            return;
        }

        heightMap.putIfAbsent(height, new ArrayList<>());
        heightMap.get(height).add(node);
        node.setHeigthInTree(height);

        treeHeight = Math.max(treeHeight, height + 1);

        for (int id : node.getOperationMap().keySet()) {
            ProductionNode childNode = findNodeByOperation(id);
            if (childNode != null) {
                fillTreeHeight(childNode, height + 1);
            }
        }
    }

    /**
     * Finds a node based on its operation ID.
     *
     * @param id The operation ID to search for.
     * @return The corresponding {@link ProductionNode}, or {@code null} if not found.
     *
     * Complexity: O(n) - Searches through the list of nodes.
     */
    private ProductionNode findNodeByOperation(int id) {
        for (ProductionNode node : nodesOfTree) {
            if (node.getOperationID() == id) {
                return node;
            }
        }
        return null;
    }

    /**
     * Gets nodes of tree.
     *
     * @return A list of all nodes in the tree. Complexity: O(1) - Simple field access.
     */
    public List<ProductionNode> getNodesOfTree() {
        return nodesOfTree;
    }

    /**
     * Gets height map.
     *
     * @return A map of nodes grouped by their height in the tree. Complexity: O(1) - Simple field access.
     */
    public Map<Integer, List<ProductionNode>> getHeightMap() {
        return heightMap;
    }

    /**
     * Gets operation node id.
     *
     * @return A map of operation IDs to their corresponding nodes. Complexity: O(1) - Simple field access.
     */
    public Map<Integer, ProductionNode> getOperationNodeID() {
        return operationNodeID;
    }

    /**
     * Gets materials.
     *
     * @return A map of item IDs to nodes representing materials. Complexity: O(1) - Simple field access.
     */
    public Map<Integer, ProductionNode> getMaterials() {
        return materials;
    }

    /**
     * Gets raw materials.
     *
     * @return A map of raw material IDs to their corresponding nodes. Complexity: O(1) - Simple field access.
     */
    public Map<Integer, ProductionNode> getRawMaterials() {
        return rawMaterials;
    }

    /**
     * Gets items.
     *
     * @return the items
     */
    public Map<Integer, Article> getItems() {
        return items;
    }

    /**
     * Gets tree log.
     *
     * @return The log containing details of tree traversal and operations. Complexity: O(1) - Simple field access.
     */
    public String getTreeLog() {
        return treeLog.toString();
    }

    /**
     * Traverses and logs the production tree.
     * <p>
     * Complexity: O(1) - Simple field access.
     */
    public void printTree(){
        printNode(nodesOfTree.get(0), 0, "");
    }

    /**
     * Prints and logs details of a node and its child nodes recursively.
     *
     * @param node   The current node.
     * @param level  The current level in the tree.
     * @param indent The indentation string for formatting the output. Complexity: O(n * m), where n is the number of nodes and m is the average number of operations or materials per node.
     */
    public void printNode(ProductionNode node, int level, String indent) {
        String currentIndent = indent + (level > 1 ? "├─ " : "");

        String operationDescription = getOpDescripion(node.getOperationID());
        String itemName = getItemName(node.getItemID());

        treeLog.append(currentIndent).append("Operation: (").append(node.getOperationID()).append(") ").append(operationDescription).append("\n");
        treeLog.append(currentIndent).append("  Item: (").append(node.getItemID()).append(") ").append(itemName)
                .append(", Quantity: ").append(node.getItemQuantity()).append("\n");

        if (!node.getOperationMap().isEmpty()) {
            treeLog.append(currentIndent).append("  Operations:\n");
            for (Map.Entry<Integer, Float> entry : node.getOperationMap().entrySet()) {
                String operationDescription2 = getOpDescripion(entry.getKey());
                treeLog.append(currentIndent).append("    ├─ ").append(operationDescription2)
                        .append(", Quantity: ").append(entry.getValue()).append("\n");

                ProductionNode childNode = getNodeByOperationID(entry.getKey());

                if (childNode != null) {
                    String newIndent = currentIndent + "    │  ";
                    printNode(childNode, level + 1, newIndent);
                } else {
                    treeLog.append(currentIndent).append("    └─ Warning: Missing operation node for ID ")
                            .append(entry.getKey()).append("\n");
                }
            }
        } else {
            treeLog.append(currentIndent).append("  (No operations)\n");
        }

        if (!node.getMaterialMap().isEmpty()) {
            treeLog.append(currentIndent).append("  Materials:\n");
            for (Map.Entry<Integer, Float> entry : node.getMaterialMap().entrySet()) {
                String materialName = getItemName(entry.getKey());
                treeLog.append(currentIndent).append("    ├─ (").append(entry.getKey()).append(") ").append(materialName).append(": ")
                        .append(entry.getValue()).append("\n");
            }
        } else {
            treeLog.append(currentIndent).append("  (No materials)\n");
        }
    }


    /**
     * Gets node by operation id.
     *
     * @param operationID the operation id
     * @return the node by operation id Complexity: O(1) - Simple field access.
     */
    public ProductionNode getNodeByOperationID(int operationID) {
        return getOperationNodeID().get(operationID);
    }

    /**
     * Get op descripion string.
     *
     * @param id the id
     * @return the string O(n), where n is the number of operations in the list.
     */
    String getOpDescripion(int id){
        for(Operation operation : operations) {
            if (operation.getOperationID() == id) {
                return operation.getDescription();
            }
        }
        return null;
    }

    /**
     * Get item name string.
     *
     * @param id the id
     * @return the string O(n), where n is the number of items in the list.
     */
    public String getItemName(int id){
        Article item = items.get(id);
        if (item != null) {
            return item.getItemName();
        }
        return null;
    }

    /**
     * Calculates the total quantity of materials needed for production.
     *
     * @return A map with total quantities per material and per operation.
     */
    public Map<String, Double> calculateTotalMaterialsAndOperations() {
        Map<String, Double> totals = new HashMap<>(); //O(1)
        double totalMaterials = calculateNodeTotals(nodesOfTree.get(0), totals);// O(N*(M+O))
        totals.put("Total Materials", totalMaterials); //O(1)
        return totals; //O(1)
    }// Complexidade total O(N*(M+O) onde N é o número de nós na árvore, M é o número médio de materiais por nó e O é o número médio de operações por nó.

    /**
     * Recursively calculates the total quantity of materials and time for the production tree.
     *
     * @param node   The current node being processed.
     * @param totals A map to accumulate totals by operation and material.
     * @return The total quantity of materials under this node.
     */
    public double calculateNodeTotals(ProductionNode node, Map<String, Double> totals) {
        if (node == null) {
            return 0; // O(1)
        }
        double materialSum = 0; // O(1)

        for (Map.Entry<Integer, Float> entry : node.getMaterialMap().entrySet()) { // O(M)
            String materialName = getItemName(entry.getKey()); // O(1)
            double quantity = entry.getValue(); // O(1)

            materialSum += quantity; // O(1)

            totals.put(materialName, totals.getOrDefault(materialName, 0.0) + quantity); // O(1)
        }

        for (Map.Entry<Integer, Float> entry : node.getOperationMap().entrySet()) { // O(O)
            int operationID = entry.getKey(); // O(1)
            ProductionNode childNode = getNodeByOperationID(operationID); // O(1)

            if (childNode != null) {
                double childMaterialSum = calculateNodeTotals(childNode, totals);

                String operationName = getOpDescripion(operationID); // O(1)
                totals.put(operationName, totals.getOrDefault(operationName, 0.0) + childMaterialSum); // O(1)

                materialSum += childMaterialSum; // O(1)
            }
        }

        return materialSum; // O(1)
    } // Complexidade total O(N*(M+O) onde N é o número de nós do grafo, M é o número médio de materiais por nó e O é o número médio de operações por nó.


    /**
     * Performs quality checks on operations based on priorities.
     * Operations closer to the root have higher priority.
     * Prints the ID, name, and priority of each operation.
     *
     * @return boolean boolean
     */
    public boolean qualityCheckByPriorityInteractive() {
        // Complexidade: O(1)
        Map<Integer, Integer> operationPriorities = new HashMap<>();

        // Complexidade: O(1)
        Map<Integer, String> operationStatuses = new HashMap<>();

        // Complexidade: O(n), onde n é o número de nós na árvore.
        for (Map.Entry<Integer, List<ProductionNode>> entry : heightMap.entrySet()) {
            int height = entry.getKey(); // Obtém a altura atual. Complexidade: O(1)
            for (ProductionNode node : entry.getValue()) {
                // Complexidade: O(1) por inserção no mapa.
                operationPriorities.put(node.getOperationID(), height);
            }
        }

        // Complexidade: O(n log n), onde n é o número de operações.
        List<Operation> sortedOperations = operations.stream()
                .sorted((op1, op2) -> Integer.compare(
                        operationPriorities.getOrDefault(op2.getOperationID(), Integer.MAX_VALUE), // Obtém prioridade do op2.
                        operationPriorities.getOrDefault(op1.getOperationID(), Integer.MAX_VALUE))) // Obtém prioridade do op1.
                .toList(); // Converte o stream para lista.

        // Complexidade: O(1)
        Scanner scanner = new Scanner(System.in);

        // Complexidade: O(n), onde n é o número de operações.
        for (Operation operation : sortedOperations) {
            // Complexidade: O(1)
            System.out.printf("\nPerform quality check for Operation ID: %d (%s), Priority: %d%n",
                    operation.getOperationID(),
                    operation.getDescription(),
                    operationPriorities.getOrDefault(operation.getOperationID(), Integer.MAX_VALUE));

            // Complexidade: O(1)
            System.out.println("Enter 'yes' to mark as done, or 'no' to skip:");

            // Complexidade: O(n), onde n é o comprimento da entrada.
            String input = scanner.nextLine().trim().toLowerCase();

            if ("yes".equals(input)) {
                // Complexidade: O(1)
                operationStatuses.put(operation.getOperationID(), "Completed");
                System.out.printf("Quality check for Operation ID %d completed.%n", operation.getOperationID());
            } else if ("no".equals(input)) {
                // Complexidade: O(1)
                operationStatuses.put(operation.getOperationID(), "Skipped");
                System.out.printf("Skipped quality check for Operation ID %d.%n", operation.getOperationID());
            } else {
                // Complexidade: O(1)
                operationStatuses.put(operation.getOperationID(), "Skipped");
                System.out.println("Invalid input. Skipping this operation.");
            }
        }

        // Complexidade: O(1)
        System.out.println("\n╔═════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                      QUALITY CHECK RESULTS                          ║");
        System.out.println("╠═════════════════════════════════════════════════════════════════════╣");
        System.out.printf("║ %-15s │ %-25s │ %-8s │ %-10s ║%n", "Operation ID", "Description", "Priority", "Status");
        System.out.println("╠═════════════════════════════════════════════════════════════════════╣");

        // Complexidade: O(n), onde n é o número de operações.
        for (Operation operation : sortedOperations) {
            // Complexidade: O(1) por acesso aos mapas.
            int priority = operationPriorities.getOrDefault(operation.getOperationID(), Integer.MAX_VALUE);
            String status = operationStatuses.getOrDefault(operation.getOperationID(), "Skipped");

            // Complexidade: O(1) por operação.
            System.out.printf("║ %-15d │ %-25s │ %-8d │ %-10s ║%n",
                    operation.getOperationID(),
                    operation.getDescription(),
                    priority,
                    status);
        }

        // Complexidade: O(1)
        System.out.println("╚═════════════════════════════════════════════════════════════════════╝");

        // Complexidade: O(1)
        return true;
    } // O cálculo das prioridades e a ordenação das operações dominam a complexidade do método O(nlogn)).

    /**
     * Retrieves and displays the critical path operations based on tree depth.
     * Operations with greater depth are prioritized.
     */
    public void displayCriticalPath() {

        PriorityQueue<ProductionNode> priorityQueue = new PriorityQueue<>(
                Comparator.comparingInt(ProductionNode::getHeigthInTree).reversed() // O(1)
        );

        for (List<ProductionNode> nodesAtDepth : heightMap.values()) {
            priorityQueue.addAll(nodesAtDepth); // O(NlogN)
        }

        System.out.println("Critical Path Operations (Sorted by Importance/Depth):"); // O(1)
        System.out.println("╔════════════════════════════════════════════════════════════════════╗"); // O(1)
        System.out.println("║ Operation ID │ Item ID │ Description                │ Depth        ║"); // O(1)
        System.out.println("╠════════════════════════════════════════════════════════════════════╣"); // O(1)

        while (!priorityQueue.isEmpty()) {
            ProductionNode node = priorityQueue.poll(); // O(logN)
            System.out.printf(
                    "║ %-13d │ %-7d │ %-25s │ %-12d ║%n",
                    node.getOperationID(),
                    node.getItemID(),
                    getOpDescripion(node.getOperationID()), // O(1)
                    node.getHeigthInTree()
            ); // O(1)
        }

        System.out.println("╚════════════════════════════════════════════════════════════════════╝"); // O(1)
    } // A complexidade total do metodo é O(NlogN), onde N é o número total de nós.


    /**
     * Returns a list of nodes forming the critical path, sorted by depth.
     *
     * @return List of nodes in the critical path.
     */
    public List<ProductionNode> getCriticalPath() {
        PriorityQueue<ProductionNode> priorityQueue = new PriorityQueue<>(
                Comparator.comparingInt(ProductionNode::getHeigthInTree).reversed() // O(1)
        );

        for (List<ProductionNode> nodesAtDepth : heightMap.values()) {
            priorityQueue.addAll(nodesAtDepth); // O(NlogN)
        }

        List<ProductionNode> criticalPath = new ArrayList<>();
        while (!priorityQueue.isEmpty()) {
            criticalPath.add(priorityQueue.poll()); // O(NlogN)
        }
        return criticalPath;
    } //A complexidade total do metodo é O(NlogN), onde N é o numero total de nós no grafico represntado pelo heightMap.

    /**
     * Returns the list of operations.
     *
     * @return The list of operations. Complexity: O(1), simple fiel acess
     */
    public List<Operation> getOperations() {
        return operations;
    }

    /**
     * Clears the content of the log.
     * <p>
     * Complexity: O(1), as it simply resets the length of the log.
     */
    public void cleanLog() {
        treeLog.setLength(0);
    }
}
