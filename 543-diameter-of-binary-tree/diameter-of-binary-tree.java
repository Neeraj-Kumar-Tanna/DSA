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
    public int max = 0;

    public int diameterOfBinaryTree(TreeNode root) {
      // Integer max = 0;
      diaMax(root);
      return max;
    }

    private int diaMax(TreeNode root){
      if(root == null) return 0;

      int left = diaMax(root.left);
      int right = diaMax(root.right);

      max = Math.max(max , left+right);
      // System.out.println(max);

      return 1+Math.max(left , right);
    }
}