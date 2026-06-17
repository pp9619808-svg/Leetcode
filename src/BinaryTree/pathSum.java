package BinaryTree;

public class pathSum {
    public static class Node {
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val = val;
        }
    }
    public boolean hasPath(Node root, int targetSum) {
        if (root == null) return false;
        if (root != null && root.left == null && root.right == null) {
            if (root.val == targetSum) return true;
        }
        return hasPath(root.left, targetSum - root.val) || hasPath(root.right, targetSum - root.val);

    }
    public static void main(String[] args) {
        pathSum obj = new pathSum();
        Node root = new Node(1);
        Node a = new Node(2);
        Node b = new Node(3);
        root.left = a;
        root.right = b;
        Node c = new Node(4);
        Node d = new Node(8);
        a.left = c;
        a.right = d;
        Node e = new Node(6);
        Node f = new Node(7);
        b.right = e;
        b.left =f;
        System.out.println(obj.hasPath(root,7));//1 → 2 → 4 = 7
    }
}