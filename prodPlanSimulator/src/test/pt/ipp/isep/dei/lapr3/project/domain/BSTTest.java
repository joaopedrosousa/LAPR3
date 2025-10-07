package pt.ipp.isep.dei.lapr3.project.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.lapr3.project.controller.BSTController;
import pt.ipp.isep.dei.lapr3.project.controller.TreeController;
import pt.ipp.isep.dei.lapr3.project.ui.console.BSTUI;
import pt.ipp.isep.dei.lapr3.project.ui.console.utils.Priority;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class BSTTest {
    private BSTController bstController;
    private TreeController treeController;

    @BeforeEach
    void setUp() {
        treeController = new TreeController();
        treeController.createTree();
        bstController = new BSTController(treeController);

        Article article = new Article(500, Priority.NORMAL, Arrays.asList("assemble bench", "cut bench leg"));
        article.setQuantity(0.01);
        bstController.getBinarySearchTree().insert(article);

    }
    @Test
    void testInsertionAndSizeFromController() {
        BST bst = bstController.getBinarySearchTree();
        assertEquals(7, bst.size(), "Tree size should be 7 after setup.");//7 because 6 differents
                                                                                            // quantities in the file + the
                                                                                            // added item on the set up
    }

    @Test
    void testFindNode() {
        Article article = new Article(500, Priority.NORMAL, Arrays.asList("assemble bench", "cut bench leg"));
        article.setQuantity(12);
        bstController.getBinarySearchTree().insert(article);

        BST.Node<MaterialsBST> foundNode = bstController.getBinarySearchTree()
                .find(bstController.getBinarySearchTree().getRoot(), article);

        assertNotNull(foundNode, "Node containing article should be found.");
        assertEquals(12, foundNode.getObject().getQuantityOfMaterial(),
                "Found node should have the correct material quantity.");
    }

    @Test
    void testRemoveNode() {
        // Remover o menor nó e verificar se o tamanho é atualizado corretamente
        MaterialsBST smallest = bstController.getBinarySearchTree().smallestElement();
        bstController.getBinarySearchTree().remove(smallest);

        assertEquals(6, bstController.getBinarySearchTree().size(),
                "Tree size should be 6 after removing one element.");
    }

    @Test
    void testHeightAndTraversal() {
        BST bst = bstController.getBinarySearchTree();
        assertEquals(3, bst.height(), "Tree height should be 3 with 4 elements in a balanced configuration.");

        List<MaterialsBST> inOrderList = (List<MaterialsBST>) bst.inOrder();
        assertEquals(7, inOrderList.size(), "In-order traversal should return 6 elements.");
    }
}
