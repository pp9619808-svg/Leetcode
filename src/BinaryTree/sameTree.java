package BinaryTree;

public class sameTree {
    public static class Node {
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val = val;
        }
    }
public boolean isSameTree(Node p,Node q){
        if (p==null&& q==null)return true;
        if (p==null||q==null)return false;
        if (p.val!=q.val)return false;
        return isSameTree(p.left,q.left)&&isSameTree(p.right,q.right);

}
    public static void main(String[] args) {
        sameTree obj=new sameTree();
        Node root1 = new Node(1);
        Node a = new Node(2);
        Node b = new Node(3);
        root1.left = a;
        root1.right = b;
        Node root2 = new Node(1);
        Node d = new Node(2);
        Node e = new Node(3);
        root2.left =d;
        root2.right=e;


        System.out.println(obj.isSameTree(root1,root2));
    }
}