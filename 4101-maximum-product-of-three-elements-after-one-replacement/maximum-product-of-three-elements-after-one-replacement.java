class Solution {
    public long maxProduct(int[] nums) {
      int f = Math.max(Math.abs(nums[0]) , Math.abs(nums[1]));
      int s =  Math.min(Math.abs(nums[0]) , Math.abs(nums[1]));

      for(int i =2 ; i < nums.length ; i++){
        int val = Math.abs(nums[i]);
        if(val > f){
          s = f;
          f = val;
        }
        else if(val > s){
          s = val;
        }
      }

      long res = ((long)f*s)*100000;
      return res;
      // long max = -1;
      // for(int i = 0 ; i < nums.length-2 ; i+++){
      //   long p1 = ((long)nums[i])*nums[i+1];
      //   long p2 = ((long)nums[i])*nums[i+2];

      //   max = Math.max(p1 , p2);
      // }
      // max = Math.maxa
    }
}