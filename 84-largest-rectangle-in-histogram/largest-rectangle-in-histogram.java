class Solution {
    public int largestRectangleArea(int[] heights) {
      int len = heights.length;

      Deque<Integer> q1 = new ArrayDeque<>();
      
      int[] nse = new int[len];
      for(int i = len-1 ; i >= 0 ; i--){
        int val = heights[i];
        while(!q1.isEmpty() && heights[q1.peek()] >= val){
          q1.pop();
        }

        if(q1.isEmpty()){
          nse[i] = len;
        }
        else{
          nse[i] = q1.peek();
        }

        q1.push(i);
      }

      int[] pse = new int[len];
      Deque<Integer> q2 = new ArrayDeque<>();
      for(int i = 0 ; i< len ; i++){
        int val = heights[i];
        while(!q2.isEmpty() && heights[q2.peek()] >= val){
          q2.pop();
        }

        if(q2.isEmpty()){
          pse[i] = -1;
        }
        else{
          pse[i] = q2.peek();
        }

        q2.push(i);
      }

      int max = 0;
      for(int i = 0 ; i<len ; i++){
        max = Math.max(max , heights[i]*(nse[i]-pse[i]-1));
      }

      return max;
    }
}