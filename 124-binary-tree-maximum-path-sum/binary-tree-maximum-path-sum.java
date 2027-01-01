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
    public int maxPathSum(TreeNode root) {
      int[] max = new int[1];
      max[0] = Integer.MIN_VALUE;

      maxsum(root , max);

      return max[0];
    }

  private int maxsum(TreeNode root , int[] max){
    int left = 0 , right = 0;
    if(root.left != null) left = Math.max(maxsum(root.left , max) , left);
    if(root.right != null) right = Math.max(maxsum(root.right , max) , right);

    int sum = root.val+left+right;
    // System.out.println(sum);

    max[0] = Math.max(sum , max[0]);

    return root.val+Math.max(left , right);
  }
}