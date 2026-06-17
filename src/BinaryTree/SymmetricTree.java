package BinaryTree;

public class SymmetricTree {
    public static class Node {
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val = val;
        }
    }

    public  boolean isSymmetric(Node root) {
        if (root == null) {
            return true;
        }
        return isMirror(root.left, root.right);
    }

    private  boolean isMirror(Node node1, Node node2) {
        if (node1 == null && node2 == null) {
            return true;
        }

        if (node1 == null || node2 == null) {
            return false;
        }

        return node1.val == node2.val
                && isMirror(node1.left, node2.right)
                && isMirror(node1.right, node2.left);
    }


    public static void main(String[] args) {
       SymmetricTree obj = new SymmetricTree();
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(2);

        root.left.left = new Node(3);
        root.left.right = new Node(4);

        root.right.left = new Node(4);
        root.right.right = new Node(3);

        System.out.println(obj.isSymmetric(root));

    }
}


//mathod 1
//    public boolean isSameTree(Node p,Node q){
//        if (p==null&& q==null)return true;
//        if (p==null||q==null)return false;
//        if (p.val!=q.val)return false;
//        return isSameTree(p.left,q.right)&&isSameTree(p.left,q.right);
//
//}
//    public Node invertBinary(Node root) {
//        if (root == null) return root;
//        Node temp = root.left;
//        root.left = invertBinary(root.right);
//        root.right = invertBinary(temp);
//        return root;
//    }
//    public boolean isSymmetric(Node root){
//        if (root==null)return true;
//        root.left=invertBinary(root.left);
//        return isSameTree(root.left,root.right);
//
//    }
