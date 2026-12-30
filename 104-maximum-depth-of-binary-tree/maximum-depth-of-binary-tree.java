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
    public int maxDepth(TreeNode root) {
      if(root == null) return 0;

      Deque<TreeNode> q = new ArrayDeque<>();

      q.push(root);
      int depth = 0;
      while(!q.isEmpty()){
        int len = q.size();
        for(int i = 0 ; i < len ; i++){
          root = q.pop();
          if(root.left != null) q.offerLast(root.left);
          if(root.right != null) q.offerLast(root.right);
        }
        depth++;
      }

      return depth;
    }
}