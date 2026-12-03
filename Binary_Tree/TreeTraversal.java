package Binary_Tree;

import java.util.ArrayList;
import java.util.List;

public class TreeTraversal {
    class TreeNode {
     int data;
     TreeNode left;
     TreeNode right;
     TreeNode(int val) { data = val; left = null; right = null; }
 }
    List<List<Integer>> treeTraversal(TreeNode root) {
        List<Integer> inorder=new ArrayList<>();
        List<Integer> preorder=new ArrayList<>();
        List<Integer> postorder=new ArrayList<>();
        inorderTraversal(root,inorder);
        preorderTraversal(root,preorder);
        postorderTraversal(root,postorder);
        List<List<Integer>> result=new ArrayList<>();
        result.add(inorder);
        result.add(preorder);
        result.add(postorder);
        return result;
    }
    public void inorderTraversal(TreeNode root, List<Integer> inorder){
        if(root==null){
            return;
        }
        inorderTraversal(root.left, inorder);
        inorder.add(root.data);
        inorderTraversal(root.right, inorder);
    }
     public void preorderTraversal(TreeNode root, List<Integer> preorder){
        if(root==null){
            return;
        }
        preorder.add(root.data);
        preorderTraversal(root.left, preorder);
        preorderTraversal(root.right, preorder);
    }
     public void postorderTraversal(TreeNode root, List<Integer> postorder){
        if(root==null){
            return;
        }
        postorderTraversal(root.left, postorder);
        postorderTraversal(root.right, postorder);
        postorder.add(root.data);
    }
} 
