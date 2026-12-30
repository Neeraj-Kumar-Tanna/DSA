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
      return diaMax2(root);

      // Approach -1 -----------
      // diaMax(root);
      // return max;
    }

    private int diaMax2(TreeNode root){
      if(root == null) return 0;

      int leftDepth = depth(root.left);
      int rightDepth = depth(root.right);

      int total = leftDepth + rightDepth;

      // int dia1 = 0;
      // int dia2 = 0;

      if(leftDepth > rightDepth){
        return Math.max(total , diaMax2(root.left));
      }
      else if(leftDepth < rightDepth){
        return Math.max(total , diaMax2(root.right));
      }

      return total;
    }

    private int diaMax(TreeNode root){
      if(root == null) return 0;

      int left = diaMax(root.left);
      int right = diaMax(root.right);

      max = Math.max(max , left+right);
      // System.out.println(max);

      return 1+Math.max(left , right);
    }

    private int depth(TreeNode root){
      if(root == null) return 0;

      return 1+Math.max(depth(root.left) , depth(root.right));
    }
}