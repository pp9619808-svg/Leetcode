package Stacks;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
public class PreorderTraversal {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }


    //Morris Traversal
    public static List<Integer>preorder(TreeNode root){
        List<Integer>result=new ArrayList<>();
        TreeNode curr =root;
        while (curr!=null){
            if(curr.left==null){
                result.add(curr.val);
                curr=curr.right;
            }else {
                TreeNode pred=curr.left;
                while (pred.right!=null&&pred.right!=curr){
                    pred=pred.right;
                }
                if (pred.right==null){
                    result.add(curr.val);
                    pred.right=curr;
                    curr=curr.left;
                }else {
                    pred.right=null;
                    curr=curr.right;
                }
            }
        }
        return result;
    }
    //Stack
    public static List<Integer>preOrder(TreeNode root){
        List<Integer>result = new ArrayList<>();
        if(root==null)return   result;
        Stack<TreeNode>stack= new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()){
            TreeNode node=stack.pop();
            result.add(node.val);
            if (node.right!=null){
                stack.push(node.right);
            }
            if (node.left!=null){
                stack.push(node.left);
            }
        }
        return result;

    }
    public static void main(String[] args){
        TreeNode root=new TreeNode(1);
        root.left=new TreeNode(2);
        root.right=new TreeNode(3);
        PreorderTraversal obj=new PreorderTraversal();
        System.out.println(obj.preOrder(root));
        System.out.println(obj.preorder(root));
    }
}
