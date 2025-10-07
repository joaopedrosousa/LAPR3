package pt.ipp.isep.dei.lapr3.project.domain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The type Bst.
 */
public class BST {

    /**
     * The type Node.
     *
     * @param <MaterialsBST> the type parameter
     */
    public static class Node<MaterialsBST> {
        private MaterialsBST object;
        private Node<MaterialsBST> left;
        private Node<MaterialsBST> right;

        /**
         * Instantiates a new Node.
         *
         * @param object     the object
         * @param leftChild  the left child
         * @param rightChild the right child
         */
        public Node(MaterialsBST object, Node<MaterialsBST> leftChild, Node<MaterialsBST> rightChild) {
            this.object = object;
            this.left = leftChild;
            this.right = rightChild;
        }

        /**
         * Gets object.
         *
         * @return the object
         */
        public MaterialsBST getObject() {
            return object;
        }

        /**
         * Gets left.
         *
         * @return the left
         */
        public Node<MaterialsBST> getLeft() {
            return left;
        }

        /**
         * Gets right.
         *
         * @return the right
         */
        public Node<MaterialsBST> getRight() {
            return right;
        }

        /**
         * Sets object.
         *
         * @param e the e
         */
        public void setObject(MaterialsBST e) {
            object = e;
        }

        /**
         * Sets left.
         *
         * @param leftChild the left child
         */
        public void setLeft(Node<MaterialsBST> leftChild) {
            left = leftChild;
        }

        /**
         * Sets right.
         *
         * @param rightChild the right child
         */
        public void setRight(Node<MaterialsBST> rightChild) {
            right = rightChild;
        }
    }

    /**
     * The Root.
     */
    public Node<MaterialsBST> root;

    /**
     * Instantiates a new Bst.
     */
    public BST() {
        root = null;
    }

    /**
     * Gets root.
     *
     * @return the root
     */
    public Node<MaterialsBST> getRoot() {
        return root;
    }

    /**
     * Root node.
     *
     * @return the node
     */
    protected Node<MaterialsBST> root() {
        return root;
    }

    /**
     * Is empty boolean.
     *
     * @return the boolean
     */
    public boolean isEmpty() {
        return root == null;
    }

    /**
     * Find node.
     *
     * @param node    the node
     * @param element the element
     * @return the node
     */
    public Node<MaterialsBST> find(Node<MaterialsBST> node, Article element) {
        if (node == null) {
            return null;
        }

        if (node.getObject().getQuantityOfMaterial() == element.getQuantity()) {
            if(node.getObject().getItemsWithQuantity().containsKey(element.getId())) {
                return node;
            }
            return null;
        }

        if (node.getObject().getQuantityOfMaterial() > element.getQuantity()) {
            return find(node.getLeft(), element);
        } else {
            return find(node.getRight(), element);
        }
    }

    /**
     * Insert.
     *
     * @param item the item
     */
    public void insert(Article item) {
        root = insert(item, root());
    }

    private Node<MaterialsBST> insert(Article item, Node<MaterialsBST> node) {

        if (node == null) {
            MaterialsBST newObject = new MaterialsBST(new HashMap<>(),(float) item.getQuantity());
            newObject.getItemsWithQuantity().put(item.getId(), item);
            return new Node(newObject, null, null);
        }
        if(node.getObject().getQuantityOfMaterial() == item.getQuantity()) {
            node.getObject().addItem(item);
            return node;
        }else if (node.getObject().getQuantityOfMaterial() > item.getQuantity()) {
            node.setLeft(insert(item, node.getLeft()));
        } else if (node.getObject().getQuantityOfMaterial() < item.getQuantity()) {
            node.setRight(insert(item, node.getRight()));
        }

        return node;
    }

    /**
     * Remove.
     *
     * @param element the element
     */
    public void remove(MaterialsBST element) {
        root = remove(element, root());
    }

    private Node<MaterialsBST> remove(MaterialsBST object, Node<MaterialsBST> node) {

        // Complexidade: O(1)
        if (node == null) {
            return null;
        }

        // Complexidade: O(1) (comparação de valores)
        if (object.getQuantityOfMaterial() - node.getObject().getQuantityOfMaterial() == 0) {

            // Complexidade: O(1)
            if (node.getLeft() == null && node.getRight() == null) {
                return null;
            }

            // Complexidade: O(1)
            if (node.getLeft() == null) {
                return node.getRight();
            }

            // Complexidade: O(1)
            if (node.getRight() == null) {
                return node.getLeft();
            }

            // Complexidade: O(n) no pior caso (se a subárvore direita for degenerada).
            MaterialsBST min = smallestElement(node.getRight());

            // Complexidade: O(1)
            node.setObject(min);

            // Complexidade: O(n) no pior caso.
            node.setRight(remove(min, node.getRight()));
        } else if (object.getQuantityOfMaterial() < node.getObject().getQuantityOfMaterial()) {
            // Complexidade: O(n) no pior caso.
            node.setLeft(remove(object, node.getLeft()));
        } else {
            // Complexidade: O(n) no pior caso.
            node.setRight(remove(object, node.getRight()));
        }

        // Complexidade: O(1)
        return node;
    }

    /**
     * Size int.
     *
     * @return the int
     */
    public int size() {
        // Complexidade: O(n), pois percorre todos os nós da árvore.
        return size(root);
    }

    private int size(Node<MaterialsBST> node) {
        // Complexidade: O(1)
        if (node != null) {
            // Complexidade: O(n), pois percorre todos os nós da árvore.
            return 1 + size(node.getLeft()) + size(node.getRight());
        }

        // Complexidade: O(1)
        return 0;
    }


    /**
     * Height int.
     *
     * @return the int
     */
    public int height() {
        // Complexidade: O(n), pois percorre todos os nós da árvore.
        return height(root);
    }

    /**
     * Height int.
     *
     * @param node the node
     * @return the int
     */
    public int height(Node<MaterialsBST> node) {
        // Complexidade: O(1)
        if (node == null) {
            return -1;
        }

        // Complexidade: O(n/2) no caso médio (metade dos nós na subárvore).
        int leftHeight = height(node.getLeft());

        // Complexidade: O(n/2) no caso médio (metade dos nós na subárvore).
        int rightHeight = height(node.getRight());

        // Complexidade: O(1)
        return Math.max(leftHeight, rightHeight) + 1;
    }

    /**
     * Smallest element materials bst.
     *
     * @return the materials bst
     */
    public MaterialsBST smallestElement() {
        // Complexidade: O(n) no pior caso (se a árvore for degenerada).
        return smallestElement(root());
    }

    private MaterialsBST smallestElement(Node<MaterialsBST> node) {
        // Complexidade: O(1)
        if (node.getLeft() == null) {
            return node.getObject();
        }

        // Complexidade: O(n) no pior caso (se a subárvore for degenerada).
        return smallestElement(node.getLeft());
    }

    /**
     * In order iterable.
     *
     * @return the iterable
     */
    public Iterable<MaterialsBST> inOrder() {
        // Complexidade: O(1)
        List<MaterialsBST> snapshot = new ArrayList<>();

        // Complexidade: O(n) (percorre todos os nós da árvore)
        if (root != null)
            inOrderSubtree(root, snapshot);

        // Complexidade: O(1)
        return snapshot;
    }

    private void inOrderSubtree(Node<MaterialsBST> node, List<MaterialsBST> snapshot) {
        // Complexidade: O(1)
        if (node == null)
            return;

        // Complexidade: O(n/2) no caso médio.
        inOrderSubtree(node.getLeft(), snapshot);

        // Complexidade: O(1)
        snapshot.add(node.getObject());

        // Complexidade: O(n/2) no caso médio.
        inOrderSubtree(node.getRight(), snapshot);
    }


    /**
     * In order reverse iterable.
     *
     * @return the iterable
     */
    public Iterable<MaterialsBST> inOrderReverse() {
        // Complexidade: O(1)
        List<MaterialsBST> snapshot = new ArrayList<>();


        // Complexidade: O(n) (percorre todos os nós da árvore)
        if (root != null)
            inOrderSubtreeReverse(root, snapshot);

        // Complexidade: O(1)
        return snapshot;
    }

    private void inOrderSubtreeReverse(Node<MaterialsBST> node, List<MaterialsBST> snapshot) {
        // Complexidade: O(1)
        if (node == null)
            return;

        // Complexidade: O(n/2) no caso médio.
        inOrderSubtreeReverse(node.getRight(), snapshot);

        // Complexidade: O(1)
        snapshot.add(node.getObject());

        // Complexidade: O(n/2) no caso médio.
        inOrderSubtreeReverse(node.getLeft(), snapshot);
    }

    /**
     * Nodes by level map.
     *
     * @return the map
     */
    public Map<Integer, List<MaterialsBST>> nodesByLevel() {
        // Complexidade: O(1)
        Map<Integer, List<MaterialsBST>> nodesByLevel = new HashMap<>();

        // Complexidade: O(n) (percorre todos os nós da árvore)
        if (root != null) {
            processBstByLevel(root, nodesByLevel, 0);
        }

        // Complexidade: O(1)
        return nodesByLevel;
    }

    private void processBstByLevel(Node<MaterialsBST> node, Map<Integer, List<MaterialsBST>> result, int level) {
        // Complexidade: O(1)
        if (node == null) {
            return;
        }

        // Complexidade: O(1) para o acesso e inserção no mapa.
        result.putIfAbsent(level, new ArrayList<>());
        result.get(level).add(node.getObject());

        // Complexidade: O(n/2) no caso médio.
        processBstByLevel(node.getLeft(), result, level + 1);

        // Complexidade: O(n/2) no caso médio.
        processBstByLevel(node.getRight(), result, level + 1);
    }


    public String toString() {
        // Complexidade: O(1)
        StringBuilder sb = new StringBuilder();

        // Complexidade: O(n), pois percorre todos os nós da árvore.
        toStringRec(root, 0, sb);

        // Complexidade: O(1)
        return sb.toString();
    }



    private void toStringRec(Node<MaterialsBST> root, int level, StringBuilder sb) {
        // Complexidade: O(1)
        if (root == null)
            return;

        // Complexidade: O(n/2) no caso médio.
        toStringRec(root.getRight(), level + 1, sb);

        // Complexidade: O(n), onde n é o nível é a profundidade do nó atual.
        if (level != 0) {
            for (int i = 0; i < level - 1; i++)
                sb.append("|\t");
            sb.append("|-------" + root.getObject() + "\n"); // Complexidade: O(1)
        } else {
            // Complexidade: O(1)
            sb.append(root.getObject() + "\n");
        }

        // Complexidade: O(n/2) no caso médio.
        toStringRec(root.getLeft(), level + 1, sb);
    }


    /*
    Análise de complexidade: A classe BST é eficiente para árvores balanceadas, com operações principais de inserção,
    remoção e procura sendo O(log(n)) no caso ideal. No entanto, em casos degenerados (árvores semelhantes a listas), a
    complexidade piora para O(n). Operações que envolvem percorrer todos os nós, como travessias ou cálculos de propriedades,
    têm complexidade O(n) em todos os casos.
     */




}
