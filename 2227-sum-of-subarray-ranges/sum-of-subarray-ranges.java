class Solution { 
    public long subArrayRanges(int[] nums) {
      int len = nums.length;

      long minsum = 0;
      Deque<Integer> q1 = new ArrayDeque<>();
      int af[] = new int[len];
      for(int i = len-1 ; i >= 0 ; i--){
        while(q1.size() > 0 && nums[q1.peek()] >= nums[i]){
          q1.pop();
        }
        af[i] = q1.size() > 0 ? q1.peek() : len;
        // System.out.println("af : "+ af[i]);
        q1.push(i);
      }

      int bef[] = new int[len];
      Deque<Integer> q2 = new ArrayDeque<>();
      for(int i = 0 ; i < len ; i++){
        while(q2.size() > 0 && nums[q2.peek()] > nums[i]){
          q2.pop();
        }
        bef[i] = q2.size() > 0 ? q2.peek() : -1;
        // System.out.println("bf : "+ bef[i]);
        q2.push(i);
      }

      for(int i = 0 ; i< len ; i++){
        minsum += (((long)(af[i]-i))*(i-bef[i]))*nums[i];
        // System.out.println("minsum : " + minsum + " : " + (len-af[i]) + " ; "  + (i-bef[i]));
      }

      Deque<Integer> q3 = new ArrayDeque<>();

      for(int i = len-1 ; i >= 0 ; i--){
        while(q3.size() > 0 && nums[q3.peek()] <= nums[i]){
          q3.pop();
        }
        af[i] = q3.size() > 0 ? q3.peek() : len;
        q3.push(i);
      }

      Deque<Integer> q4 = new ArrayDeque<>();
      for(int i = 0 ;i < len ; i++){
        while(q4.size() > 0 && nums[q4.peek()] < nums[i]){
          q4.pop();
        }
        bef[i] = q4.size() > 0 ? q4.peek() : -1;
        q4.push(i);
      }

      long maxsum = 0;
      for(int i =0 ; i < len ; i++){
        maxsum += (((long)(af[i]-i))*(i-bef[i]))*nums[i];
      }

      // System.out.println("max : "+ maxsum + " min : " + minsum);

      return maxsum-minsum;






      // int len= nums.length;
      // long sum = 0;
      // long mx = 0;
      // long mn = 0;
      // for(int i = 0 ; i< len ; i++){
      //   int max = nums[i];
      //   int min = nums[i];
      //   for(int j = i ; j < len ; j++){
      //     max = Math.max(max , nums[j]);
      //     min = Math.min(min , nums[j]);
      //     sum += max-min;
      //     mx += max;
      //     mn += min;
      //   }
      // }

      // System.out.println("mx : " + mx + " mn : "+ mn);

      // return sum;
    }
}