/**
 * AVLTree is a self-balancing binary search tree implementation of the AVL tree data structure.
 * It maintains the height balance property of AVL trees, ensuring efficient insertion, deletion, and search operations.
 * The tree is sorted based on the symbol of the stocks stored in each node.
 */
public class AVLTree {
    private class Node {
        Stock stock;
        Node left, right;
        int height;

        Node(Stock stock) {
            this.stock = stock;
            this.height = 1;
        }
    }

    private Node root;

    /**
     * Constructor for AVLTree
     * @param node The root node of the AVL tree
     * @return The balance factor of the node
     */
    private int balance(Node node) {
        return (node == null) ? 0 : height(node.left) - height(node.right);
    }  

    /** 
     * Method to find the node with the minimum value in the AVL tree
     * @param node The root node of the AVL tree
     */
    private Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null)
            current = current.left;
        return current;
    }

    /**
     * Method to find the height of a node in the AVL tree
     * @param node The node in the AVL tree
     * @return The height of the node
     */
    private int height(Node node) 
    { 
        if (node == null) 
            return 0; 
        return node.height; 
    } 

    /**
     * Insert a stock into the AVL tree
     * @param stock The stock to be inserted into the AVL tree
     */
    public void insert(Stock stock) {
        root = insert(root, stock);
    }

    /**
     * Insert a stock into the AVL tree
     * @param node The root node of the AVL tree
     * @param stock The stock to be inserted into the AVL tree
     */
    private Node insert(Node node, Stock stock) {
        // Implementation of AVL Tree insertion logic
        if (node == null)
            return new Node(stock);
        
        if (stock.getSymbol().compareTo(node.stock.getSymbol()) < 0)
            node.left = insert(node.left, stock);
        else if (stock.getSymbol().compareTo(node.stock.getSymbol()) > 0)
            node.right = insert(node.right, stock);
        else {
            node.stock = stock;
            return node;
        }
        
        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = balance(node);

        if (balance > 1 && stock.getSymbol().compareTo(node.left.stock.getSymbol()) < 0) 
            return rightRotate(node); 
  
        // Right Right Case 
        if (balance < -1 && stock.getSymbol().compareTo(node.right.stock.getSymbol()) > 0) 
            return leftRotate(node); 
  
        // Left Right Case 
        if (balance > 1 && stock.getSymbol().compareTo(node.left.stock.getSymbol()) > 0) { 
            node.left = leftRotate(node.left); 
            return rightRotate(node); 
        } 
  
        // Right Left Case 
        if (balance < -1 && stock.getSymbol().compareTo(node.right.stock.getSymbol()) < 0) { 
            node.right = rightRotate(node.right); 
            return leftRotate(node); 
        } 

        return node;
    }

    /**
     * Delete a stock from the AVL tree
     * @param symbol The symbol of the stock to be deleted from the AVL tree
     */
    public void delete(String symbol) {
        root = delete(root, symbol);
    }

    /**
     * Delete a stock from the AVL tree
     * @param node The root node of the AVL tree
     * @param symbol The symbol of the stock to be deleted from the AVL tree
     * @return The root node of the AVL tree after deletion
     */
    private Node delete(Node node, String symbol) {
        // Implementation of AVL Tree deletion logic
        if (node == null)
            return node;

        if (symbol.compareTo(node.stock.getSymbol()) < 0)
            node.left = delete(node.left, symbol);
        else if (symbol.compareTo(node.stock.getSymbol()) > 0)
            node.right = delete(node.right, symbol);
        else {
            if (node.left == null || node.right == null) {
                Node temp = (node.left == null) ? node.right : node.left;
                if (temp == null) {
                    temp = node;
                    node = null;
                } else
                    node = temp;
            } 
            else {
                Node temp = minValueNode(node.right);
                node.stock = temp.stock;
                node.right = delete(node.right, temp.stock.getSymbol());
            }
        }

        if (node == null)
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = balance(node);

        if (balance > 1 && balance(node.left) >= 0) 
            return rightRotate(node); 
 
        // Left Right Case 
        if (balance > 1 && balance(node.left) < 0) 
        { 
            node.left = leftRotate(node.left); 
            return rightRotate(node); 
        } 
 
        // Right Right Case 
        if (balance < -1 && balance(node.right) <= 0) 
            return leftRotate(node); 
 
        // Right Left Case 
        if (balance < -1 && balance(node.right) > 0) 
        { 
            node.right = rightRotate(node.right); 
            return leftRotate(node); 
        } 
        
        return node;
    }

    /**
     * Search for a stock in the AVL tree
     * @param symbol The symbol of the stock to be searched for in the AVL tree
     * @return The stock with the given symbol if found, null otherwise
     */
    public Stock search(String symbol) {
        Node result = search(root, symbol);
        return (result != null) ? result.stock : null;
    }

    /** 
     * Search for a stock in the AVL tree
     * @param node The root node of the AVL tree
     * @param symbol The symbol of the stock to be searched for in the AVL tree
     */
    private Node search(Node node, String symbol) {
        // Implementation of AVL Tree search logic
        if (node == null)
            return null;
        
        else if (symbol.compareTo(node.stock.getSymbol()) < 0)
            return search(node.left, symbol);
        else if (symbol.compareTo(node.stock.getSymbol()) > 0)
            return search(node.right, symbol);
        else 
            return node;
    }

    /**
     * left rotate the node
     * @param node The node to be rotated
     * @return The new root node after rotation
     */
    private Node leftRotate(Node node) {
        Node newRoot = node.right;
        node.right = newRoot.left;
        newRoot.left = node;
        node.height = Math.max(height(node.left), height(node.right)) + 1;
        newRoot.height = Math.max(height(newRoot.left), height(newRoot.right)) + 1;
        return newRoot;
    }

    /**
     * right rotate the node
     * @param node The node to be rotated
     * @return The new root node after rotation
     */
    private Node rightRotate(Node node) {
        Node newRoot = node.left;
        node.left = newRoot.right;
        newRoot.right = node;
        node.height = Math.max(height(node.left), height(node.right)) + 1;
        newRoot.height = Math.max(height(newRoot.left), height(newRoot.right)) + 1;
        return newRoot;
    }

    /**
     * In-order traversal of the AVL tree
     */
    public void inOrderTraversal() {
        inOrderTraversal(root);
    }

    /**
     * In-order traversal of the AVL tree
     * @param node The root node of the AVL tree
     */
    private void inOrderTraversal(Node node) {
        if (node != null) {
            inOrderTraversal(node.left);
            System.out.println(node.stock);
            inOrderTraversal(node.right);
        }
    }

    /** 
     * Pre-order traversal of the AVL tree
     */
    public void preOrderTraversal() {
        preOrderTraversal(root);
    }

    /** 
     * Pre-order traversal of the AVL tree
     * @param node The root node of the AVL tree
     */
    private void preOrderTraversal(Node node) {
        if (node != null) {
            System.out.println(node.stock);
            preOrderTraversal(node.left);
            preOrderTraversal(node.right);
        }
    }

    /** 
     * Post-order traversal of the AVL tree
     */
    public void postOrderTraversal() {
        postOrderTraversal(root);
    }

    /** 
     * Post-order traversal of the AVL tree
     * @param node The root node of the AVL tree
     */
    private void postOrderTraversal(Node node) {
        if (node != null) {
            postOrderTraversal(node.left);
            postOrderTraversal(node.right);
            System.out.println(node.stock);
        }
    }


}
