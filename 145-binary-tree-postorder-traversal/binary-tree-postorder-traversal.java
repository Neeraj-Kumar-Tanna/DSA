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
    public List<Integer> postorderTraversal(TreeNode root) {
      if(root == null){
        return new ArrayList<>();
      }
      Deque<TreeNode> st1 = new ArrayDeque<>();
      Deque<TreeNode> st2 = new ArrayDeque<>();

      st1.push(root);

      while(!st1.isEmpty()){
        root = st1.pop();
        st2.push(root);
        if(root.left != null) st1.push(root.left);
        if(root.right != null) st1.push(root.right);
      }

      List<Integer> res = new ArrayList<>();
      while(!st2.isEmpty()){
        res.add(st2.pop().val);
      }

      return res;

      // Approach -----1.find Mid-Right-Left 2.  reverse the res list------

      // List<Integer> res = new ArrayList<>();
      // Deque<TreeNode> q = new ArrayDeque<>();

      // while(true){
      //   if(root == null){
      //     if(q.isEmpty()) break;
      //     root = q.pop().left;
      //   }
      //   else{
      //     res.add(root.val);
      //     q.push(root);
      //     root = root.right;
      //   }
      // }

      // Collections.reverse(res);

      // return res;


      // Approach- Recursion ----------

      // List<Integer> res = new ArrayList<>();
      // postOrder(root , res);
      // return res;
    }

    private void postOrder(TreeNode root , List<Integer> res){
      if(root == null) return;

      postOrder(root.left , res);
      postOrder(root.right , res);
      res.add(root.val);

      return;
    }
}