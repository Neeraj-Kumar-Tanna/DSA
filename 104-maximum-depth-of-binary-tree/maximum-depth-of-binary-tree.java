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

      int depth = rec(root);

      return  depth;


      //Approach-2 -- not working

      // Deque<TreeNode> q = new ArrayDeque<>();
      // q.push(root);
      // int depth = 0;

      // int cnt = 0;
      // while(true){
      //   if(root == null){
      //     if(q.isEmpty()) break;

      //     root = q.pop().right;
      //     if(root == null) cnt--;
      //   }
      //   else{
      //     cnt++;
      //     depth = Math.max(depth , cnt);
      //     q.push(root);
      //     root = root.left;
      //   }
      //   // System.out.println("cnt : " + cnt + " depth " + depth);
      // }

      // return depth;


      //--Approach - O(n) - levelBylevel traversal------------

      // while(!q.isEmpty()){
      //   int len = q.size();
      //   for(int i = 0 ; i < len ; i++){
      //     root = q.pop();
      //     if(root.left != null) q.offerLast(root.left);
      //     if(root.right != null) q.offerLast(root.right);
      //   }
      //   depth++;
      // }

      // return depth;
    }

    private int rec(TreeNode root){
      if(root == null) return 0;

      return 1+Math.max(rec(root.left) , rec(root.right));
    }
}