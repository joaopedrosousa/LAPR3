package pt.ipp.isep.dei.lapr3.project.controller;

import pt.ipp.isep.dei.lapr3.project.domain.Article;
import pt.ipp.isep.dei.lapr3.project.domain.BST;
import pt.ipp.isep.dei.lapr3.project.domain.MaterialsBST;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/**
 * The type Bst controller.
 */
public class BSTController {
    private BST binarySearchTree;
    private TreeController treeController;
    private List<Article> itemList;

    /**
     * Instantiates a new Bst controller.
     *
     * @param treeController the tree controller
     */
    public BSTController(TreeController treeController) {
        this.treeController = treeController;
        binarySearchTree = new BST();
        mapTreeByQuantity();
    }

    private void mapTreeByQuantity() {
        assert treeController != null;
        Map<Integer, Article> itemListMap = treeController.getProductionTree().getItems();
        if (itemListMap == null) {
            itemList = new ArrayList<>();
            return;
        }

        itemList = new ArrayList<>(itemListMap.values());
        itemList.sort(Comparator.comparingDouble(Article::getQuantity));

        insertToFormBalancedTree(itemList, 0, itemList.size() - 1);
    }

    private void insertToFormBalancedTree(List<Article> sortedList, int start, int end) {
        if (start > end) {
            return;
        }

        // Find the middle element (O(1))
        int mid = (start + end) / 2;

        binarySearchTree.insert(sortedList.get(mid));

        insertToFormBalancedTree(sortedList, start, mid - 1);
        insertToFormBalancedTree(sortedList, mid + 1, end);
    }

    /**
     * Generate tree decrescing order iterable.
     *
     * @return the iterable
     */
    public Iterable<MaterialsBST> generateTreeDecrescingOrder() {
        return binarySearchTree.inOrderReverse();
    }

    /**
     * Generate tree increscing order iterable.
     *
     * @return the iterable
     */
    public Iterable<MaterialsBST> generateTreeIncrescingOrder() {
        return binarySearchTree.inOrder();
    }

    /**
     * Gets binary search tree.
     *
     * @return the binary search tree
     */
    public BST getBinarySearchTree() {
        return binarySearchTree;
    }

}
