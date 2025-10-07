package pt.ipp.isep.dei.lapr3.project.domain;

import java.util.Map;
import java.util.Objects;

/**
 * The type Materials bst.
 */
public class MaterialsBST implements Comparable<MaterialsBST>{
    private float quantityOfMaterial;
    private Map<Integer, Article> itemsWithQuantity;

    /**
     * Instantiates a new Materials bst.
     *
     * @param itemsWithQuantity  the items with quantity
     * @param quantityOfMaterial the quantity of material
     */
    public MaterialsBST(Map<Integer, Article> itemsWithQuantity, float quantityOfMaterial) {
        this.itemsWithQuantity = itemsWithQuantity;
        this.quantityOfMaterial = quantityOfMaterial;
    }

    /**
     * Gets quantity of material.
     *
     * @return the quantity of material
     */
    public float getQuantityOfMaterial() {
        return quantityOfMaterial;
    }

    /**
     * Sets quantity of material.
     *
     * @param quantityOfMaterial the quantity of material
     */
    public void setQuantityOfMaterial(float quantityOfMaterial) {
        this.quantityOfMaterial = quantityOfMaterial;
    }

    /**
     * Gets items with quantity.
     *
     * @return the items with quantity
     */
    public Map<Integer, Article> getItemsWithQuantity() {
        return itemsWithQuantity;
    }

    /**
     * Sets items with quantity.
     *
     * @param itemsWithQuantity the items with quantity
     */
    public void setItemsWithQuantity(Map<Integer, Article> itemsWithQuantity) {
        this.itemsWithQuantity = itemsWithQuantity;
    }

    /**
     * Add item.
     *
     * @param item the item
     */
    public void addItem(Article item) {
        getItemsWithQuantity().put(item.getId(), item);
    }

    @Override
    public int compareTo(MaterialsBST anotherObject) {
        return (int) (this.quantityOfMaterial - anotherObject.quantityOfMaterial);
    }

    @Override
    public boolean equals(Object anotherObject) {
        if (anotherObject == null || getClass() != anotherObject.getClass()) return false;
        MaterialsBST materialsBST = (MaterialsBST) anotherObject;
        return Float.compare(quantityOfMaterial, materialsBST.quantityOfMaterial) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(quantityOfMaterial);
    }

    @Override
    public String toString() {
        StringBuilder quantitiesLog = new StringBuilder();
        quantitiesLog.append("Quantity: ").append(quantityOfMaterial).append("\n[ ");

        int num = itemsWithQuantity.size();
        int qtd = 1;
        for (Article item : itemsWithQuantity.values()) {
            quantitiesLog.append(item.getId());
            if (qtd < num) {
                quantitiesLog.append(", ");
            }
            qtd++;
        }
        quantitiesLog.append(" ]");
        return quantitiesLog.toString();
    }

}
