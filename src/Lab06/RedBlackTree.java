package Lab06;

import java.util.ArrayList;
import java.util.List;

public class RedBlackTree {
    private static class Node {
        int value;
        boolean red = true;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    private Node root;

    private boolean isRed(Node node) {
        return node != null && node.red;
    }

    public void add(int value) {
        root = insert(root, value);
        root.red = false;
    }

    private Node insert(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }
        if (value < node.value) {
            node.left = insert(node.left, value);
        } else if (value > node.value) {
            node.right = insert(node.right, value);
        } else {
            return node;
        }
        return balance(node);
    }

    private Node rotateLeft(Node node) {
        Node pivot = node.right;
        node.right = pivot.left;
        pivot.left = node;
        pivot.red = node.red;
        node.red = true;
        return pivot;
    }

    private Node rotateRight(Node node) {
        Node pivot = node.left;
        node.left = pivot.right;
        pivot.right = node;
        pivot.red = node.red;
        node.red = true;
        return pivot;
    }

    private void flipColors(Node node) {
        node.red = !node.red;
        node.left.red = !node.left.red;
        node.right.red = !node.right.red;
    }

    private Node balance(Node node) {
        if (isRed(node.right) && !isRed(node.left)) {
            node = rotateLeft(node);
        }
        if (isRed(node.left) && isRed(node.left.left)) {
            node = rotateRight(node);
        }
        if (isRed(node.left) && isRed(node.right)) {
            flipColors(node);
        }
        return node;
    }

    public void remove(int value) {
        if (root == null) {
            return;
        }
        if (!isRed(root.left) && !isRed(root.right)) {
            root.red = true;
        }
        root = delete(root, value);
        if (root != null) {
            root.red = false;
        }
    }

    private Node moveRedLeft(Node node) {
        flipColors(node);
        if (isRed(node.right.left)) {
            node.right = rotateRight(node.right);
            node = rotateLeft(node);
            flipColors(node);
        }
        return node;
    }

    private Node moveRedRight(Node node) {
        flipColors(node);
        if (isRed(node.left.left)) {
            node = rotateRight(node);
            flipColors(node);
        }
        return node;
    }

    private Node delete(Node node, int value) {
        if (value < node.value) {
            if (node.left == null) {
                return node;
            }
            if (!isRed(node.left) && !isRed(node.left.left)) {
                node = moveRedLeft(node);
            }
            node.left = delete(node.left, value);
            return balance(node);
        }

        if (isRed(node.left)) {
            node = rotateRight(node);
        }
        if (node.right == null) {
            return value == node.value ? null : node;
        }
        if (!isRed(node.right) && !isRed(node.right.left)) {
            node = moveRedRight(node);
        }
        if (value == node.value) {
            node.right = replaceWithMinimum(node.right, node);
        } else {
            node.right = delete(node.right, value);
        }
        return balance(node);
    }

    private Node replaceWithMinimum(Node node, Node target) {
        if (node.left == null) {
            target.value = node.value;
            return null;
        }
        if (!isRed(node.left) && !isRed(node.left.left)) {
            node = moveRedLeft(node);
        }
        node.left = replaceWithMinimum(node.left, target);
        return balance(node);
    }

    public List<Integer> inOrder() {
        List<Integer> values = new ArrayList<>();
        inOrder(root, values);
        return values;
    }

    private void inOrder(Node node, List<Integer> values) {
        if (node == null) {
            return;
        }
        inOrder(node.left, values);
        values.add(node.value);
        inOrder(node.right, values);
    }

    public void printTree() {
        if (root == null) {
            System.out.println("Дерево порожнє.");
            return;
        }
        printTree(root, "", "Корінь");
    }

    private void printTree(Node node, String indent, String label) {
        if (node == null) {
            return;
        }
        String color = node.red ? "R" : "B";
        System.out.println(indent + label + ": " + node.value + " (" + color + ")");
        printTree(node.left, indent + "    ", "<");
        printTree(node.right, indent + "    ", ">");
    }
}
