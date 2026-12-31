package Binary_Tree;

public class LowestCommonAncestor {
 public class TreeNode {
     int val;
     TreeNode left;
     TreeNode right;
     TreeNode(int x) { val = x; }
 }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode curr=root;
        while(curr!=null){
            if(p.val>curr.val && q.val>curr.val){
                curr=curr.right;
            }
            else if(p.val<curr.val && q.val<curr.val){
                curr=curr.left;
            }
            else{
                return curr;
            }
        }
        return null;
    }
}
