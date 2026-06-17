package BinaryTree;

public class convertSortedArry {
    public static class Node {
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val = val;
        }}


    public static   Node sortedArry(int[]num){
        return  build(num,0,num.length-1);
    }
    public static  Node build(int[]nums,int left,int right){
        if(left>right)return null;
        int mid = (left+right)/2;
        Node root =new Node(nums[mid]);
        root.left=build(nums,left,mid-1);
        root.right=build(nums,mid+1,right);
        return root;
    }


    public static void inorder(Node root) {

        if (root == null) return;

        inorder(root.left);

        System.out.print(root.val + " ");

        inorder(root.right);
    }

        public static void main(String[] args) {


            int[] num = {-10, -3, 0, 5, 9};
            Node root = sortedArry(num);
            inorder(root);
            sortedArry(num);
        }
    }