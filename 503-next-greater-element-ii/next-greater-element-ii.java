class Solution {
    public int[] nextGreaterElements(int[] nums) {
      int len = nums.length;

      Deque<Integer> q = new ArrayDeque<>();
      int[] res = new int[len];

      int ptr = 0;
      for(ptr = 0 ; ptr < len-1 ; ptr++){
        if(nums[ptr] > nums[len-1]){
          q.push(nums[ptr]);
          break;
        }
      }

      for(int i = len-1 ; i >= 0 ; i--){
        int val = nums[i];
        while(q.size() > 0 && val >= q.peek()){
          q.pop();
        }
        while(ptr < i && q.size() == 0){
          if(nums[ptr] > val){
            q.push(nums[ptr]);
            break;
          }
          else{
            ptr++;
          }
        }
        if(q.size() == 0){
          res[i] = -1;
        }
        else{
          res[i] = q.peek();
        }
        q.push(val);
      }

      // for(int i = len-1 ; i >= 0 ; i--){
      //   int val = nums[i];
      //   if(ptr < i && q.size() > 0&& val < q.peek()){
      //     res[i] = q.peek();
      //   }
      //   else{
      //     while(q.size() > 0 && val > q.peek()){
      //       q.pop();
      //     }
      //     if(q.size() == 0 && ptr < i){
      //       while(ptr < i && val >= nums[ptr]){
      //         ptr++;
      //       }
      //       if(ptr < i){
      //         q.push(nums[ptr]);
      //       }
      //     }
      //   }

      //   res[i] = q.peek();
      //   q.push(val);
      // }

      return res;
    }
}