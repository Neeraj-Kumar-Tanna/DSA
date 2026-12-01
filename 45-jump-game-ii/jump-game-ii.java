class Solution {
    public int jump(int[] nums) {
      int len = nums.length;
      int prev = len -1;
      int steps = 0;
        
      while(prev != 0){
        for(int i = 0 ; i<prev ; i++){
          if(i+nums[i] >= prev){
            prev = i;
            steps++;
            break;
          }
        }
      }

      return steps;
    }
}