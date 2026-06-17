package BinaryTree;

public class InvertBinaryTree {
    public static class Node {
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val = val;
        }
    }
    public void printPreOrder(Node root) {
        if (root == null) return;
        System.out.print(root.val + " ");
        printPreOrder(root.left);
        printPreOrder(root.right);
    }
    public Node invertBinary(Node root) {
        if (root == null) return root;

//        Node temp = root.left;
//        root.left = invertBinary(root.right);
//        root.right = invertBinary(temp);

        Node r=root.left;
        Node l=root.right;
        root.left=invertBinary(r);
        root.right=invertBinary(l);
    return root;
    }

        public Node invertTree(Node root) {
            if (root == null) {
                return null;
            }

            // swap left and right
            Node temp = root.left;
            root.left = root.right;
            root.right = temp;

            // invert subtrees
            invertTree(root.left);
            invertTree(root.right);

            return root;

    }

    public static void main(String[] args){
       InvertBinaryTree obj=new InvertBinaryTree();
        Node root = new Node(1);
        Node a = new Node(2);
        Node b = new Node(3);
        root.left = a;
        root.right = b;
        Node c = new Node(4);
        Node d = new Node(5);
        a.left = c;
        a.right = d;
        Node e = new Node(6);
        Node f = new Node(7);
        b.right = e;
        b.left = f;
      //before inversion
        System.out.print("Befor : ");
        obj.printPreOrder(root);
        //invert
        obj.invertBinary(root);
        //After inversion
        System.out.print("\nAfter : ");
        obj.printPreOrder(root);
    }
}
