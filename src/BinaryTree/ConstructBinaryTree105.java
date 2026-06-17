package BinaryTree;
//105
public class ConstructBinaryTree105 {

    public static class Node {
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val = val;
        }
    }

    public Node helper(int[] preoder, int prelo, int prehi ,int[] inoder, int inlo, int inhi) {
if(prelo>prehi)return null;
Node root= new Node(preoder[prelo]);
int i=inlo;

while (i<=inhi&&inoder[i]!=preoder[prelo]) {
    i++;
}
int leftsize = i-inlo;
root.left=helper(preoder,prelo+1,prelo+leftsize,inoder,inlo,i-1);

root.right=helper(preoder,prelo+leftsize+1,prehi,inoder,i+1,inhi);
  return root;
    }
    public Node BuildTree(int[] preorder, int[] inorder){
        int n=preorder.length;
        return helper(preorder,0,n-1,inorder,0,n-1);
    }
    // ✅ Print Preorder (for checking)
    public void printPreorder(Node root) {
        if (root == null) return;

        System.out.print(root.val + " ");
        printPreorder(root.left);
        printPreorder(root.right);
    }
    public static void main(String[] args) {
        ConstructBinaryTree105 obj = new ConstructBinaryTree105();

        int[] preorder = {3,9,20,15,7};
        int[] inorder  = {9,3,15,20,7};
Node root=obj.BuildTree(preorder,inorder);
obj.printPreorder(root);

    }
}
