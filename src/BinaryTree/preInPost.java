package BinaryTree;

import java.util.LinkedList;
import java.util.Queue;

public class preInPost {
    public static void pip(int n) {
        if (n == 0) return;
        System.out.println("Pre "+n);
        pip(n-1);
        System.out.println("In "+n);
        pip(n-1);
        System.out.println("Post "+n);
    }
    public static class Node{
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val=val;
        }
    }
    public static void preoeder(Node root){
        //preoder is root left right
        if (root==null)return;
        System.out.print(root.val);
        preoeder(root.left);
        preoeder(root.right);
    }
    public static void inoeder(Node root){
        //inoder is left right root
        if (root==null)return;
        inoeder(root.left);
        System.out.print(root.val);
        inoeder(root.right);
    }
    public static void posoeder(Node root){
        //posoder is  left right root
        if (root==null)return;
        posoeder(root.left);
        posoeder(root.right);
        System.out.print(root.val);
    }
    public static void nthLevel(Node root,int n){
        //nthLevel is root left right
        if (root==null)return;
        if (n==1)System.out.print(root.val+" ");
        nthLevel(root.left,n-1);
        nthLevel(root.right,n-1);
    }
    public static void bfs(Node root){
        Queue<Node> q =new LinkedList<>();
        if (root!=null) q.add(root);
        while (q.size()>0){
            Node temp=q.peek();
            if (temp.left!=null)q.add(temp.left);
            if (temp.right!=null)q.add(temp.right);
            System.out.print(temp.val+" ");
q.remove();
        }
    }
    public static int hight(Node root){
if(root==null)return 0;
if (root.left==null&&root.right==null)return 0;
return 1+Math.max(hight(root.left),hight(root.right));
    }
    public static void main(String[] args) {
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
        Node f=new Node(7);
        b.left = e;
        b.right=f;
        preoeder(root);//1 2 4 5 3 6 7
       // inoeder(root);//4 2 5 1 6 3 7
    //    posoeder(root);//4 5 2 6 7 3 1
      //  bfs(root);//1 2 3 4 5 6 7



//        int level= hight(root)+1;
//        for (int i=0;i<=level;i++){//1
//            nthLevel(root,i);      //2 3
//            System.out.println();  //4 5 6 7
//        }
}}