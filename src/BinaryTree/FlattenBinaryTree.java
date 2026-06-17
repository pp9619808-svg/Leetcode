package BinaryTree;

import org.w3c.dom.Node;

public class FlattenBinaryTree {
    public static class Node {
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val = val;
        }
    }
    public static void flatten(Node root) {
        if (root == null) return;
        Node leftTree = root.left;
        Node rightTree = root.right;
        root.left=null;
        flatten(leftTree);
        flatten(rightTree);
        root.right = leftTree;
        Node temp = leftTree;
        while (temp != null && temp.right != null) {
            temp = temp.right;
        }

        if (temp != null) temp.right = rightTree;
else  root.right=rightTree;
return;
    }
    public static void print(Node root) {
        while (root != null) {
            System.out.print(root.val + " -> ");
            root = root.right;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Node root = new Node(10);
        Node a = new Node(5);
        Node b = new Node(-3);
        root.left = a;
        root.right = b;
        Node c = new Node(3);
        Node d = new Node(2);
        a.left = c;
        a.right = d;
        Node e = new Node(11);
        b.right = e;
        Node f = new Node(3);
        Node g = new Node(-2);
        c.left = f;
        c.right = g;
        flatten(root);
        print(root);
    }
}