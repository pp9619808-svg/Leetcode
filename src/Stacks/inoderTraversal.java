package Stacks;


import javax.swing.tree.TreeNode;
import java.util.*;

public class inoderTraversal {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }
        public static List<Integer>inorder(TreeNode root){
        List<Integer>result =new ArrayList<>();
        TreeNode current = root;
        while (current!=null){
            if(current.left==null){
              result.add(current.val);
              current=current.right;
            }else {
                TreeNode pred=current.left;
                while (pred.right!=null&& pred.right!=current){
                    pred=pred.right;
                }
                if (pred.right==null){
                    pred.right=current;
                    current=current.left;
                }
                else {
                    pred.right=null;
                    result.add(current.val);
                    current=current.right;
                }
            }
        }
        return result;
    }


    public static List<Integer>Inorder(TreeNode root){

        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;

        while (current != null || !stack.isEmpty()) {

            // go to leftmost node
            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            current = stack.pop();
            result.add(current.val);

            // move to right
            current = current.right;
        }

        return result;
    }
    public static void main(String[] args){
        TreeNode root = new TreeNode(1);
        root.left= new TreeNode(2);
        root.right = new TreeNode(3);

        // ✅ correct call
        System.out.println(inorder(root));
        System.out.println(Inorder(root));
    }
}
