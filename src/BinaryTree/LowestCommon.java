package BinaryTree;

public class LowestCommon {
    public static class Node {
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val = val;
        }
    }
    public boolean contain(Node root, Node node) {
        if (root==null)return false;
if (root==node)return  true;
return contain(root.left,node)||contain(root.right,node);


    }
public Node lowestCommon(Node root,Node p,Node q){
        if (p==null||q==null)return root;
        if (p==q)return p;
        boolean leftp=contain(root.left,p);
        boolean rightq=contain(root.right,q);
        if ((leftp && rightq)||(!leftp&&rightq))return root;
        if (leftp&& !rightq)return lowestCommon(root.left,p,q);
       if (!leftp && rightq)return lowestCommon(root.right,p,q);
       return root;
}
    public static void main(String[] args) {
        LowestCommon obj=new LowestCommon();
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
        b.left = f;
        Node lca=obj.lowestCommon(root,c,d);
        System.out.println(lca.val);
    }
}