class Solution {
    public int majorityElement(int[] nums) {

      int val = nums[0];
      int cnt = 0;

      for(int i = 0 ; i< nums.length ; i++){
        if(nums[i] == val){
          cnt++;
        }
        else{
          cnt--;
          if(cnt < 0){
            cnt = 0;
            val = nums[i];
          }
        }
      }

      return val;






























        // int cnt = 0;
        // int val = nums[0];

        // for(int i = 0;  i < nums.length ; i++){
        //     if(val == nums[i]) cnt++;
        //     else cnt--;

        //     if(cnt < 0){
        //         val = nums[i]; 
        //         cnt = 0;
        //     }
        // }


        // return val;












        //optimal approach : moore voting algorithm

        // int count = 1;
        // int element = nums[0];
        // for(int i = 1 ; i < nums.length ;i++){
            
        //     if(element == nums[i]) count++;
        //     else count--;

        //     if(count == 0){
        //         count++;
        //         element = nums[i];
        //     }
        // }

        // return element;






        // better approach : hashmap

        // if(nums.length == 1){
        //     return nums[0];
        // }
        // HashMap<Integer , Integer> mp = new HashMap<>();
        // for(int i = 0 ; i < nums.length ;i++){
        //     mp.put(nums[i] , mp.getOrDefault(nums[i] , 0) +1);
        //     if(mp.containsKey(nums[i]) && (mp.get(nums[i]) > nums.length/2)){
        //         return nums[i];
        //     }
        // }
        // return nums[0];
    }
}