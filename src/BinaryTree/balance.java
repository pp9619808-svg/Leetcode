package BinaryTree;

public class balance {
 public   static class Node{
        int val;
        Node left;
        Node right;
       public Node(int val){
           this.val=val;

       }
    }

     static boolean isBlance(Node root){
        return hight(root)!=-1;
    }
    static int hight(Node root){
    if (root==null)return 0;

     int left=hight(root.left);
     if (root.left!=null)left++;

     int right =hight(root.right);
     if (root.right!=null)right++;

     if(Math.abs(left-right)>1)return -1;
        return Math.max(left,right)+1;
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
       System.out.println( isBlance(root));
       System.out.println(hight(root));


    }
}
