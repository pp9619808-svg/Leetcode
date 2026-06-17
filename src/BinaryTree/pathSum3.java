package BinaryTree;
import  java.util.*;
public class pathSum3 {
    public static class Node {
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val = val;
        }
    }

    public static   int noOfPaths(Node root,long targetSum){
        if(root==null)return 0;
        int count=0;

        if ((long)(root.val)==targetSum) count ++;

        return  count+noOfPaths(root.left,targetSum-(long)(root.val))+noOfPaths(root.right,targetSum-(long)(root.val));
    }

    public static int pathSum(Node root,int  targetSum) {
if(root==null)return 0;
        int count = noOfPaths(root,(long)(targetSum));
count+=(pathSum(root.left,targetSum)+pathSum(root.right,targetSum));
return count;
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
        Node f=new Node(3);
        Node g=new Node(-2);
        c.left=f;
        c.right=g;
        Node h=new Node(1);
        d.right=h;
        int targetSum=8;
     System.out.println(pathSum(root,targetSum));
    }
}


