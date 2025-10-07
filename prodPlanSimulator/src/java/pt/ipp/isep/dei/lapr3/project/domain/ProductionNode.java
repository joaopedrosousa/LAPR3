package pt.ipp.isep.dei.lapr3.project.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * The {@code ProductionNode} class represents a node in the production tree.
 * Each node corresponds to an operation and its associated item, with information
 * about the materials and operations it depends on.
 */
public class ProductionNode {
    private int operationID;
    private int itemID;
    private int heigthInTree;
    private double itemQuantity;
    private Map<Integer, Float> operationMap;
    private Map<Integer, Float> materialMap;
    private List<ProductionNode> children;

    /**
     * Constructs a {@code ProductionNode} with the specified operation ID, item ID,
     * item quantity, and associated maps for operations and materials.
     *
     * @param operationID  the unique identifier for the operation
     * @param itemID       the unique identifier for the item
     * @param itemQuantity the quantity of the item
     * @param operationMap a map of operation IDs to their respective quantities
     * @param materialMap  a map of material IDs to their respective quantities
     */
    public ProductionNode(int operationID, int itemID, double itemQuantity, Map<Integer, Float> operationMap, Map<Integer, Float> materialMap) {
        this.operationID = operationID;
        this.itemID = itemID;
        this.heigthInTree = 0;
        this.itemQuantity = itemQuantity;
        this.operationMap = operationMap;
        this.materialMap = materialMap;
        this.children = new ArrayList<>();
    }

    /**
     * Gets the unique identifier for the operation.
     *
     * @return the operation ID
     */
    public int getOperationID() {
        return operationID;
    }

    /**
     * Gets the unique identifier for the item.
     *
     * @return the item ID
     */
    public int getItemID() {
        return itemID;
    }

    /**
     * Gets the quantity of the item associated with this node.
     *
     * @return the item quantity
     */
    public double getItemQuantity() {
        return itemQuantity;
    }

    /**
     * Gets the map of operations required by this node.
     * The map associates operation IDs with their respective quantities.
     *
     * @return the operation map
     */
    public Map<Integer, Float> getOperationMap() {
        return operationMap;
    }

    /**
     * Gets the map of materials required by this node.
     * The map associates material IDs with their respective quantities.
     *
     * @return the material map
     */
    public Map<Integer, Float> getMaterialMap() {
        return materialMap;
    }

    /**
     * Update material quantity.
     *
     * @param materialID  the material id
     * @param newQuantity the new quantity
     */
    public void updateMaterialQuantity(int materialID, float newQuantity) {
        if (materialMap.containsKey(materialID)) {
            materialMap.put(materialID, newQuantity);
            System.out.println();
        }
    }

    /**
     * Retrieves the quantity of a specific material by its ID.
     *
     * @param id the material ID
     * @return the quantity of the material, or {@code null} if the material ID is not found
     */
    public double getItemQuantityByID (int id) {
        return materialMap.get(id);
    }

    /**
     * Sets the map of operations required by this node.
     *
     * @param operationMap the new operation map
     */
    public void setOperationMap(Map<Integer, Float> operationMap) {
        this.operationMap = operationMap;
    }

    /**
     * Sets the map of materials required by this node.
     *
     * @param materialMap the new material map
     */
    public void setMaterialMap(Map<Integer, Float> materialMap) {
        this.materialMap = materialMap;
    }

    /**
     * Sets the quantity of the item associated with this node.
     *
     * @param itemQuantity the new item quantity
     */
    public void setItemQuantity(double itemQuantity) {
        this.itemQuantity = itemQuantity;
    }

    /**
     * Returns the child nodes of this node.
     *
     * @return List of child nodes.
     */
    public List<ProductionNode> getChildren() {
        return children;
    }

    /**
     * Sets the height of this node in the production tree.
     *
     * @param heigthInTree the height in the tree
     */
    public void setHeigthInTree(int heigthInTree) {
        this.heigthInTree = heigthInTree;
    }

    /**
     * Gets the height of this node in the production tree.
     *
     * @return the height in the tree
     */
    public int getHeigthInTree() {
        return heigthInTree;
    }

}