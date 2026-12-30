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
    public boolean isSameTree(TreeNode p, TreeNode q) {
      Deque<TreeNode> stk1 = new ArrayDeque<>();
      Deque<TreeNode> stk2 = new ArrayDeque<>();

      while(true){
        if(p == null && q == null){
          if(stk1.isEmpty() && stk2.isEmpty()) break;

          p = stk1.pop().right;
          q = stk2.pop().right;
        }
        else{
          if(p == null) return false;
          if(q == null) return false;

          if(p.val != q.val) return false;
          stk1.push(p);
          stk2.push(q);
          p = p.left;
          q = q.left;
        }
      }

      return true;


      //Approach ---Recursion---
      // return same(p , q);
    }

    private boolean same(TreeNode p , TreeNode q){
      if(p == null && q == null) return true;
      if(p == null) return false;
      if(q == null) return false;
      if(p.val != q.val) return false;

      boolean val1 = same(p.left , q.left);

      boolean val2 = same(p.right , q.right);

      return val1&&val2;
    }
}