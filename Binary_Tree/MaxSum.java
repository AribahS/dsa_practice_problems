package Binary_Tree;

public class MaxSum {

 public class TreeNode {
     int val;
     TreeNode left;
     TreeNode right;
     TreeNode() {}
     TreeNode(int val) { this.val = val; }
     TreeNode(int val, TreeNode left, TreeNode right) {
         this.val = val;
         this.left = left;
         this.right = right;
     }
 }

    int maxSum=Integer.MIN_VALUE;
    private int findMaxGain(TreeNode root){
        if(root==null){
            return 0;
        }
        int leftGain=Math.max(0, findMaxGain(root.left));
        int rightGain=Math.max(0, findMaxGain(root.right));
        int currentPath=root.val+leftGain+rightGain;
        maxSum=Math.max(maxSum, currentPath);
        return root.val+Math.max(leftGain,rightGain);
    }
    public int maxPathSum(TreeNode root) {
        findMaxGain(root);
        return maxSum;
    }
}

