class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
      int len = nums.length;
      int[] res = new int[len-k+1];

      Deque<Integer> q = new ArrayDeque<>();
      for(int i = 0 ; i < k-1 ; i++){
        int val = nums[i];
        while(!q.isEmpty() && val > q.peekLast()){
          q.pollLast();
        }
        q.offer(val);
      }

      

      int st = 0 , end = k-1 , ptr = 0;
      while(end < len){
        int val = nums[end];
        while(!q.isEmpty() && val > q.peekLast()){
          q.pollLast();
        }
        q.offer(val);
        
        res[ptr++] = q.peekFirst();
        if(nums[st] == q.peekFirst()){
          q.pollFirst();
        }
        st++;
        end++;
      }

      return res;
    }
}