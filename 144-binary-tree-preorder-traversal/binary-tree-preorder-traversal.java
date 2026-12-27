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
    public List<Integer> preorderTraversal(TreeNode root) {

      List<Integer> res = new ArrayList<>();
      Deque<TreeNode> q = new ArrayDeque<>();

      while(true){
        if(root == null){
          if(q.isEmpty()) break;
          root = q.pop().right;
        }
        else{
          res.add(root.val);
          q.push(root);
          root = root.left;
        }
      }

      return res;


      // Approach ---Recursion-----------

      // List<Integer> res = new ArrayList<>();
      // preorder(root , res);
      // return res;
    }

    private static void preorder(TreeNode root , List<Integer> res){
      if(root == null) return ;

      res.add(root.val);
      preorder(root.left , res);
      preorder(root.right , res);

      return;
    }
}