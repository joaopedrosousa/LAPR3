package pt.ipp.isep.dei.lapr3.project.domain;

/**
 * The type Boo tree node.
 */
public class BOOTreeNode {
    private ProductionNode productionNode;
    private BOOTreeNode left;
    private BOOTreeNode right;

    /**
     * Instantiates a new Boo tree node.
     *
     * @param productionNode the production node
     */
    public BOOTreeNode(ProductionNode productionNode) {
        this.productionNode = productionNode;
    }

    /**
     * Gets production node.
     *
     * @return the production node
     */
    public ProductionNode getProductionNode() {
        return productionNode;
    }

    /**
     * Gets left.
     *
     * @return the left
     */
    public BOOTreeNode getLeft() {
        return left;
    }

    /**
     * Sets left.
     *
     * @param left the left
     */
    public void setLeft(BOOTreeNode left) {
        this.left = left;
    }

    /**
     * Gets right.
     *
     * @return the right
     */
    public BOOTreeNode getRight() {
        return right;
    }

    /**
     * Sets right.
     *
     * @param right the right
     */
    public void setRight(BOOTreeNode right) {
        this.right = right;
    }
}
