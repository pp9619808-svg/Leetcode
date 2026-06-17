package BinaryTree;


import javax.swing.tree.TreeNode;

public class LowestcommonAncestorBinaryTree {
    public static class Node {
            int val;
            Node left;
            Node right;

            public Node(int val) {
                this.val = val;
            }

            // Check if node exists in subtree
            public static boolean contain(Node root, Node node) {
                if (root == null) return false;

                if (root == node) return true;

                return contain(root.left, node) ||
                        contain(root.right, node);
            }

            // Lowest Common Ancestor
            public static Node lowestCommonAncestor(Node root, Node p, Node q) {

                if (root == null) return null;

                if (root == p || root == q) return root;

                boolean leftp = contain(root.left, p);
                boolean leftq = contain(root.left, q);

                // Both nodes on left side
                if (leftp && leftq)
                    return lowestCommonAncestor(root.left, p, q);

                // Both nodes on right side
                if (!leftp && !leftq)
                    return lowestCommonAncestor(root.right, p, q);

                // One node on left and one on right
                return root;
            }
        }

        public static void main(String[] args) {

            Node root = new Node(3);

            Node a = new Node(5);
            Node b = new Node(1);

            root.left = a;
            root.right = b;

            Node c = new Node(6);
            Node d = new Node(2);

            a.left = c;
            a.right = d;

            Node e = new Node(0);
            Node f = new Node(8);

            b.right = e;
            b.left = f;
            Node g=new Node(7);
            Node h=new Node(4);
             d.left=g;
             d.right=h;

            Node ans = Node.lowestCommonAncestor(root, c, d);

            System.out.println("LCA = " + ans.val);
        }
    }