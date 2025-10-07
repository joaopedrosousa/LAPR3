package pt.ipp.isep.dei.lapr3.project.domain;

import pt.ipp.isep.dei.lapr3.project.ui.console.utils.Priority;

import java.util.List;

/**
 * The type Article.
 */
public class Article {
    private int id;
    private String itemName;
    private Priority priority;
    private List<String> operations;
    private int currentOperationIndex = 0;
    private int arrivalTime;
    private int processedTime = 0;
    private double quantity;

    /**
     * Instantiates a new Article.
     *
     * @param idItem     the id item
     * @param priority   the priority
     * @param operations the operations
     */
    public Article(int idItem, Priority priority, List<String> operations) {
        this.id = idItem;
        this.priority = priority;
        this.operations = operations;
        this.arrivalTime = 0;
    }

    /**
     * Instantiates a new Article.
     *
     * @param idItem   the id item
     * @param itemName the item name
     */
    public Article(int idItem, String itemName) {
        this.id = idItem;
        this.itemName = itemName;
    }

    /**
     * Gets the processed time
     *
     * @return the processed time
     */
    public int getProcessedTime() {
        return processedTime;
    }


    /**
     * Gets item name.
     *
     * @return the item name
     */
    public String getItemName() {
        return itemName;
    }

    /**
     * Gets id.
     *
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * Gets priority.
     *
     * @return the priority
     */
    public Priority getPriority() {
        return priority;
    }

    /**
     * Gets operations.
     *
     * @return the operations
     */
    public List<String> getOperations() {
        return operations;
    }

    /**
     * Gets the next operation.
     *
     * @return the next operation or null if there are no more operations or if the operations list is null.
     */
    public String getNextOperation() {
        if (operations != null && currentOperationIndex < operations.size()) {
            return operations.get(currentOperationIndex);
        }
        return null; // Retorna null se a lista for null ou o índice for inválido
    }


    /**
     * Sets the processed time
     *
     * @param newProcessedTime the new processed time to be added
     */
    public void setProcessedTime(int newProcessedTime) {
        processedTime = processedTime + newProcessedTime;
    }

    /**
     * Sets the quantity
     *
     * @param quantity the quantity
     */
    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    /**
     * Gets quantity.
     *
     * @return the quantity
     */
    public double getQuantity() {
        return quantity;
    }

    /**
     * Move to next operation.
     */
    public void moveToNextOperation() {
        if (currentOperationIndex < operations.size()) {
            currentOperationIndex++;
        }
    }

    /**
     * Has more operations boolean.
     *
     * @return the boolean
     */
    public boolean hasMoreOperations() {
        return currentOperationIndex < operations.size();
    }

    /**
     * Gets arrival time.
     *
     * @return the arrival time
     */
    public int getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Sets arrival time.
     *
     * @param arrivalTime the arrival time
     */
    public void setArrivalTime(int arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    /**
     * toString method
     * @return toString
     */
    @Override
    public String toString() {
        return "Article{" +
                "itemId=" + id +
                ", priority=" + priority +
                ", operations=" + operations +
                '}';
    }

    /**
     * Sets operations.
     *
     * @param operations the operations
     */
    public void setOperations(List<String> operations) {
        this.operations = operations;
    }
}
