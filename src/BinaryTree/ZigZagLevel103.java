package BinaryTree;

public class ZigZagLevel103 {
    public static class Node {
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val = val;
        }
    }

    public static int hight(Node root) {
        if (root == null) return 0;
        if (root.left == null && root.right == null) return 0;
        return 1 + Math.max(hight(root.left), hight(root.right));
    }

    public static void nthLevel(Node root, int n) {
        //nthLevel is root left right
        if (root == null) return;
        if (n == 1) System.out.print(root.val + " ");

        nthLevel(root.left, n - 1);
        nthLevel(root.right, n - 1);
    }
    public static void nthLevel2(Node root, int n) {
        //nthLevel is root left right
        if (root == null) return;
        if (n == 1) System.out.print(root.val + " ");
        nthLevel2(root.right, n - 1);
        nthLevel2(root.left, n - 1);
    }

    public static void main(String[] args) {
        SymmetricTree obj = new SymmetricTree();
        Node root = new Node(1);
        Node a = new Node(2);
        Node b = new Node(3);
        root.left = a;
        root.right = b;
        Node c = new Node(4);
        Node d = new Node(5);
        a.left = c;
        a.right = d;
        Node e = new Node(7);
        Node f = new Node(8);
        b.right = e;
        b.left = f;

        System.out.println(hight(root));



        int level = hight(root) + 1;
        for (int i = 0; i <= level; i++) {//1
            if (i%2!=0)
            nthLevel(root,i);
            else
            nthLevel2(root, i);      //2 3
            System.out.println();  //4 5 6 7
        }
    }
}