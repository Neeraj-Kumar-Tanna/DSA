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
    public List<List<Integer>> levelOrder(TreeNode root) {
      List<List<Integer>> res = new ArrayList<>();
      if(root == null){
        return res;
      }
      
      List<Integer> vals = new ArrayList<>();
      Deque<TreeNode> q = new ArrayDeque<>();
      q.push(root);

      while(!q.isEmpty()){
        List<Integer> li = new ArrayList<>();
        int lev = q.size();
        for(int i = 0 ;i < lev ; i++){
          root = q.pollFirst();
          li.add(root.val);
          if(root.left != null) q.offerLast(root.left);
          if(root.right != null) q.offerLast(root.right);
        }

        if(li.size() > 0) res.add(li);
      }

      return res;
    }
}