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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        
      Deque<TreeNode> q = new ArrayDeque<>();
      List<List<Integer>> res = new ArrayList<>();

      //edge Case
      if(root == null) return res;

      q.push(root);
      boolean rtl = false;
      while(!q.isEmpty()){
        List<Integer> in = new ArrayList<>();
        int qlen = q.size();

        if(rtl){
          for(int i = 0 ;i < qlen ; i++){
            root = q.pollLast();
            in.add(root.val);

            if(root.right != null) q.push(root.right);
            if(root.left != null) q.push(root.left);
          }
        }
        else{
          for(int i = 0 ;i < qlen ; i++){
            root = q.pollFirst();
            in.add(root.val);
            if(root.left != null) q.offerLast(root.left);
            if(root.right != null) q.offerLast(root.right);
          }
        }
        
        

        // if(rtl) Collections.reverse(in);
        res.add(in);
        rtl = !rtl;
      }

      return res;


      // Approach-1 we can optimize Collection.reverse;

      // Deque<TreeNode> q = new ArrayDeque<>();
      // List<List<Integer>> res = new ArrayList<>();

      // //edge Case
      // if(root == null) return res;

      // q.push(root);
      // boolean rtl = false;
      // while(!q.isEmpty()){
      //   List<Integer> in = new ArrayList<>();
      //   int qlen = q.size();
      //   for(int i = 0 ;i < qlen ; i++){
      //     root = q.pollFirst();
      //     in.add(root.val);
      //     if(root.left != null) q.offerLast(root.left);
      //     if(root.right != null) q.offerLast(root.right);
      //   }

      //   // if(rtl) Collections.reverse(in);
      //   res.add(in);
      //   rtl = !rtl;
      // }

      // return res;
    }
}