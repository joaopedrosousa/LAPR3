package pt.ipp.isep.dei.lapr3.project.domain;

import pt.ipp.isep.dei.lapr3.project.ui.console.utils.Priority;

/**
 * The type Order.
 */
public class Order {
    private final int orderId;
    private final int itemId;
    private final Priority priority;
    private final int quantity;

    /**
     * Instantiates a new Order.
     *
     * @param orderId  the order id
     * @param itemId   the item id
     * @param priority the priority
     * @param quantity the quantity
     */
    public Order(int orderId, int itemId, Priority priority, int quantity) {
        this.orderId = orderId;
        this.itemId = itemId;
        this.priority = priority;
        this.quantity = quantity;
    }

    /**
     * Gets order id.
     *
     * @return the order id
     */
    public int getOrderId() {
        return orderId;
    }

    /**
     * Gets item id.
     *
     * @return the item id
     */
    public int getItemId() {
        return itemId;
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
     * Gets quantity.
     *
     * @return the quantity
     */
    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", itemId=" + itemId +
                ", priority=" + priority +
                ", quantity=" + quantity +
                '}';
    }
}
