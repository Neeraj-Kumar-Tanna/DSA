class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
      int len = nums.length;

      HashMap<Integer , Integer> mp = new HashMap<>();
      mp.put(0 , 1);
      int cnt = 0;
      int res = 0;

      for(int i = 0 ; i < len ; i++){
        if(nums[i]%2 == 1) cnt++;
        res += mp.getOrDefault(cnt-k , 0);
        mp.put(cnt , mp.getOrDefault(cnt , 0)+1);
      }

      return res;
















      // int len = nums.length;

      // int st = 0 , end = 0;
      // int cnt = 0;
      // int res = 0;
      // while(end < len){
      //   if(nums[end]%2 == 1) cnt++;

      //   if(cnt == k){
      //     res++;
      //     for(int i = end+1 ; i < len ; i++){
      //       if(nums[i]%2 == 0) res++;
      //       else break;
      //     }
      //   }
      //   else if(cnt > k){
      //     while(st<=end && cnt > k){
      //       if(nums[st]%2 == 1) cnt--;
      //       st++;
      //     }

      //     if(st <= end && cnt == k){
      //       res++;
      //       for(int i = end+1 ; i < len ; i++){
      //         if(nums[i]%2 == 0) res++;
      //         else break;
      //       }
      //     }
      //   }

      //   end++;
      // }

      // return res;
    }
}