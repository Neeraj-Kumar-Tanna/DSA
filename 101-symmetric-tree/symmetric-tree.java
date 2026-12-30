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
    public boolean isSymmetric(TreeNode root) {
      if(root == null) return false;

      return rec(root.left , root.right);
    }

    private boolean rec(TreeNode p , TreeNode q){
      if(p == null && q == null) return true;
      if(p == null || q == null) return false;
      if(q.val != p.val) return false;

      if( !rec(p.left , q.right) ||
      !rec(p.right , q.left)) return false;

      return true;
    }
}