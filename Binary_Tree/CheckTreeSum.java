package Binary_Tree;
/*
Children Sum Property in Binary Tree
Given the root of a binary tree, return true if and only if every node’s value is equal 
to the sum of the values stored in its left and right children.
For any missing ( null ) child, its value is treated as 0.
A leaf node automatically satisfies the rule because both children are null.
*/
public class CheckTreeSum {
    public class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int x) { val = x; }
    }
    public boolean checkTree(TreeNode root) {

        if (root == null ||
            (root.left == null && root.right == null)) {
            return true;
        }

        int left = (root.left != null) ? root.left.val : 0;
        int right = (root.right != null) ? root.right.val : 0;

        if (root.val != left + right) {
            return false;
        }

        return checkTree(root.left) &&
               checkTree(root.right);
    }
}
