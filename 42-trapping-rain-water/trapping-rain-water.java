class Solution {
    public int trap(int[] height) {
      int len = height.length;

      Deque<Integer> q = new ArrayDeque<>();
      q.offerFirst(height[0]);

      int water = 0;

      for(int i = 1; i < len ;i++){
        int val = height[i];
        if(val >= q.peekFirst()){
          water += q.peekFirst()*(q.size()-1);
          q.pollFirst();
          while(q.size() > 0){
            water -= q.pollFirst();
          }
          q.offerLast(val);
        }
        else{
          q.offerLast(val);
        }
      }

      int lastwater = 0;
      Deque<Integer> q2 = new ArrayDeque<>();
      q2.offerFirst(q.pollLast());
      while(q.size() > 0){
        int val = q.pollLast();
        if(val >= q2.peekFirst()){
          lastwater += q2.peekFirst()*(q2.size()-1);
          q2.pollFirst();
          while(q2.size() > 0){
            lastwater -= q2.pollFirst();
          }
          q2.push(val);
        }
        else{
          q2.offerLast(val);
        }
      }

      water += lastwater;

      // System.out.println(q);

      return water;
      
    }
}