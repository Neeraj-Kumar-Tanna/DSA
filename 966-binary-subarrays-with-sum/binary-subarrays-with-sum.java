class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {

      int len = nums.length;

      int cnt = 0;

      for(int i = 0 ; i < len ; i++){
        int sum = 0;
        for(int j = i ; j < len ; j++){
          sum += nums[j];
          if(sum == goal) cnt++;
          else if(sum > goal) break;
        }
      }

      return cnt;



      // int len = nums.length;

      // int sum = nums[0];
      // int st = 0  , end=1;
      // int cnt = 0;

      // while(end < len){
      //   if(sum == goal){
      //     cnt++;
      //     for(int i = end+1; i < len ; i++){
      //       if(nums[i] == 0) cnt++;
      //       else break;
      //     }
      //     sum -= nums[st];
      //     st++;
      //     if(st > end) end = st;
      //   }
      //   else if(sum < goal){
      //     sum += nums[end];
      //     end++;
      //   }
      //   else{
      //     sum -= nums[st];
      //     st++;
      //   }
      // }

      // return cnt;



















        // HashMap<Integer , Integer > mp = new HashMap<>();
        // mp.put(0 , 1);
        // int sum =0 , count = 0;
       
        // for(int i = 0 ; i < nums.length ; i++){
        //     sum += nums[i];
        //     count += mp.getOrDefault(sum - goal , 0);
        //     mp.put(sum , mp.getOrDefault(sum , 0) + 1);
        // }

        // return count;









        // int sum = nums[0];
        // int l = 0 , r = 0;
        // int count = 0;

        // while(l<= r &&  r < nums.length){
        //     if(sum == goal){    
        //         count++;
                
        //         r++;
        //         sum += nums[r];    
        //         int TL = l;
        //         int TS = sum;
        //         while(TL <= r){
        //             if(TS == goal) count++;
        //             else break;
        //             TS -= nums[TL];
        //             TL++;
        //         }
        //         r++;
        //         if(r == nums.length) break;
        //         sum+=nums[r];
        //     }
        //     else if(sum < goal){
        //         r++;
        //         sum+=nums[r];
        //     }
        //     else{
        //         l++;
        //     }
        // }

        // return count;






        // int l = 0 , r = 0;
        // int sum = arr[0];
        // int len = nums.length;
        // int count = 0;
        // while(l<=r && r < len){
        //     if(sum < goal r < len-1){
        //         r++;
        //     }
        //     else if(sum == goal){
                
        //     }
        // }







        // int[] arr = new int[nums.length+1];
        // arr[0] = 0;
        // int sum = 0 ,count = 0;
        // for(int i = 1 ;i < arr.length ;i++){
        //     sum += nums[i-1];
        //     arr[i] = sum;
        // }

        // for(int i = 0 ; i < arr.length-1 ; i++){
        //     for(int j = i+1; j < arr.length ; j++){
        //         int x = arr[j] - arr[i];
        //         if( x == goal ){
        //             count++;
        //         }
        //         else if(x > goal){
        //             break;
        //         }     
        //     }
        // }

        // return count;








        // int l = 0 , r = 0;
        // int len = nums.length;
        // int sum = nums[0];
        // int count = 0 ;
        // while(l<=r){
        //     if(sum==goal){
        //         count++;
        //         if(r < len-1){
        //             r++;
        //             sum += nums[r];
        //         }
        //         else{
        //             sum -= nums[l];
        //             l++;
        //         } 
        //     }
        //     else if(sum < goal && r < len-1){
        //         r++;
        //         sum += nums[r];
        //     }
        //     else{
        //         sum -= nums[l];
        //         l++;
        //     }
        // }

        // return count;
    }
}