package BinaryTree;

import javax.swing.tree.TreeNode;

import static javax.swing.Spring.height;

public class DiameterOfBinaryTree {
    public   static class Node{

    int val;
        Node left;
        Node right;
       public Node(int val) {
           this.val = val;


       }}
    public static int  height(Node root){
 if(root==null ||root.left==null&&root.right==null)return 0;
 return 1+ Math.max(height(root.left),height(root.right));
    }
    public static int diameterOfBinaryTree(Node root) {
if ( root==null||root.left==null&&root.right==null)return 0;
        int leftDiameter = diameterOfBinaryTree(root.left);
        int rightDiameter = diameterOfBinaryTree(root.right);
        int mid = height(root.left)+height(root.right);
        if (root.left!=null)mid++;
   if(root.right!=null)mid++;
   int max=Math.max(mid,
                Math.max(leftDiameter, rightDiameter));

    return max;
    }



    public static void main(String[] args){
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
        Node f=new Node(7);
        b.right = e;
        b.left=f;

       System.out.println(diameterOfBinaryTree (root));




        }
}
