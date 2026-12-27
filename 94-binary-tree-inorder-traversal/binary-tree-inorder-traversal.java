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
    public List<Integer> inorderTraversal(TreeNode root) {

      List<Integer> res = new ArrayList<>();
      Deque<TreeNode> q = new ArrayDeque<>();

      while(true){
        if(root == null){
          if(q.isEmpty()) break;

          res.add(q.peek().val);
          root = q.pop().right;
        }
        else{
          q.push(root);
          root = root.left;
        }
      }

      return res;




      //----Recursion Approach-----------

      // List<Integer> res = new ArrayList<>();
      // inorder(root , res);
      // return res;
    }

    private static void inorder(TreeNode root , List<Integer> res){
      if(root == null){
        return;
      }

      inorder(root.left , res);

      res.add(root.val);

      inorder(root.right , res);

      return;
    }
}