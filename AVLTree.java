package trees;

import models.Stock;

class Node {
    Stock stock;
    Node left, right;
    int height;

    Node(Stock stock) {
        this.stock = stock;
        this.height = 1;
    }
}

public class AVLTree {

    private Node root;

    // Get height
    int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    // Get balance factor
    int getBalance(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    // Right rotate
    Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    // Left rotate
    Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    // Insert stock (based on price)
    Node insert(Node node, Stock stock) {
        if (node == null)
            return new Node(stock);

        if (stock.getPrice() < node.stock.getPrice())
            node.left = insert(node.left, stock);
        else if (stock.getPrice() > node.stock.getPrice())
            node.right = insert(node.right, stock);
        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // Left Left
        if (balance > 1 && stock.getPrice() < node.left.stock.getPrice())
            return rightRotate(node);

        // Right Right
        if (balance < -1 && stock.getPrice() > node.right.stock.getPrice())
            return leftRotate(node);

        // Left Right
        if (balance > 1 && stock.getPrice() > node.left.stock.getPrice()) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Left
        if (balance < -1 && stock.getPrice() < node.right.stock.getPrice()) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Public insert
    public void insert(Stock stock) {
        root = insert(root, stock);
    }

    // Inorder traversal (sorted by price)
    public void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            node.stock.display();
            inorder(node.right);
        }
    }

    public void display() {
        inorder(root);
    }
}