/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public boolean isBalanced(TreeNode root) {

      // return bal(root) != -1;

      return brute(root);
    }

    private boolean brute(TreeNode root){
      if(root == null) return true;

      int leftDepth = depth(root.left);
      int rightDepth = depth(root.right);

      if(Math.abs(leftDepth - rightDepth) > 1) return false;

      if(!brute(root.left) || !brute(root.right)) return false;

      return true;
    }

    private int depth(TreeNode root){
      if(root == null) return 0;

      return 1+Math.max(depth(root.left) , depth(root.right));
    }

    private int bal(TreeNode root){
      if(root == null){
        return 0;
      }

      // checking depth from bottom to top so we are not adding 1 at the beguning .

      int left = bal(root.left);
      int right = bal(root.right);

      if(left == -1 || right == -1) return -1;

      if(Math.abs(left-right) > 1) return -1;

      return 1 + Math.max(left , right);
    }
}