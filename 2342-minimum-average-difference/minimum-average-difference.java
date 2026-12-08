class Solution {
    public int minimumAverageDifference(int[] nums) {
      int len = nums.length;

      long total = 0;
      for(int i = 0 ; i < len ; i++){
        total += nums[i];
      }

      int res = 0;
      int min = Integer.MAX_VALUE;
      long cur = 0;

      for(int i = 0 ; i < len ; i++){
        cur += nums[i];
        int p = (int)(cur/(i+1));
        int s = i != len-1 ? (int)((total-cur)/(len-i-1)): 0;
        int avg = Math.abs(p-s);

        if(min > avg){
          min = avg;
          res = i;
        }
      }

      return res;




      //   int len = nums.length;

      //   long[] pref = new long[len+1];
      //   long[] suff = new long[len+1];

      //   long pref_sum = 0 , suf_sum = 0;

      //   for(int i = 0 ; i < len ; i++){
      //     pref_sum += nums[i];
      //     suf_sum += nums[len-1-i];

      //     pref[i+1] = pref_sum;
      //     suff[len-i-1] = suf_sum;
      //   }

      // int min = Integer.MAX_VALUE;
      // int res = -1;

      // for(int i = 0 ; i < len ; i++){
      //   // System.out.println("------------");
      //   // System.out.println("pref : " + pref[i+1] + "suf : " + suff[i+1]);

      //   // long f = (pref[i+1])/(i+1);

      //   // long s = i != len-1 ? (suff[i+1])/(len-i-1) : 0;
      //   // System.out.println("f : " + f + " s : " + s);

      //   // int avg = (int)Math.abs(f-s);
      //   // System.out.println("avg : "+ avg);

      //   int avg = (int)Math.abs(pref[i+1]/(i+1) - (i != len-1 ? suff[i+1]/(len-i-1) : 0));
      //   if(min > avg){
      //     min = avg;
      //     res = i;
      //   }
      // }

      // return res;
    }
}