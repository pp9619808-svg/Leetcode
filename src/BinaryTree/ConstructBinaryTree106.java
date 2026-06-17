package BinaryTree;



public class ConstructBinaryTree106 {

    public static class Node {
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val = val;
        }
    }

    int postIndex;

    public Node buildTree(int[] inorder, int[] postorder) {

        postIndex = postorder.length - 1;

        return helper(inorder, postorder, 0, inorder.length - 1);
    }

    public Node helper(int[] inorder, int[] postorder,
                       int inStart, int inEnd) {

        if (inStart > inEnd) return null;

        // Create root from postorder
        Node root = new Node(postorder[postIndex--]);

        // Find root index in inorder
        int index = 0;

        for (int i = inStart; i <= inEnd; i++) {
            if (inorder[i] == root.val) {
                index = i;
                break;
            }
        }

        // Build right subtree first
        root.right = helper(inorder, postorder, index + 1, inEnd);

        // Build left subtree
        root.left = helper(inorder, postorder, inStart, index - 1);

        return root;
    }

    // Inorder traversal for checking
    public void inorderPrint(Node root) {
        if (root == null) return;


        System.out.print(root.val + " ");

        inorderPrint(root.left);
        inorderPrint(root.right);
    }

    public static void main(String[] args) {

        ConstructBinaryTree106 obj = new ConstructBinaryTree106();

        int[] inorder = {9,3,15,20,7};

        int[] postorder = {9,15,7,20,3};

        Node root = obj.buildTree(inorder, postorder);

        obj.inorderPrint(root);
    }

}