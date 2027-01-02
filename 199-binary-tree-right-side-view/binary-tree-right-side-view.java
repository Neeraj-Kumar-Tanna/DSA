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
    public List<Integer> rightSideView(TreeNode root) {
      int max[] = new int[1];
      List<Integer> res = new ArrayList<>();

      if(root == null) return res;
      
      rec(root , 1 , max , res);

      return res;
    }

    private void rec(TreeNode root , int cur , int[] max, List<Integer> res){
      if(cur > max[0]){
        res.add(root.val);
        max[0] = cur;
      }

      if(root.right != null) rec(root.right , cur+1 , max , res);
      
      if(root.left != null) rec(root.left , cur+1 , max , res);

      return;
    }
}