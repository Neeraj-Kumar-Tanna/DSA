class Solution {
    public int candy(int[] ratings) {
      int len = ratings.length;

      int i = 1;
      int sum = 1;
      while(i < len){
        if(ratings[i-1] == ratings[i]){
          sum += 1;
          i++;
          continue;
        }

        int peak = 2;
        while(i < len && ratings[i-1] < ratings[i]){
          sum += peak;
          peak++;
          i++;
        }

        int down = 1;
        while(i < len && ratings[i-1] > ratings[i]){
          sum += down;
          down++;
          i++;
        }
        peak--;

        if(down > peak){
          sum += (down - peak);
        }
      }

      return sum;


      // Approach - 2 --------------------------

      // int len = ratings.length;

      // int left[] = new int[len];
      // left[0] = 1;
      // for(int i = 1 ; i<len ; i++){
      //   if(ratings[i-1] < ratings[i]){
      //     left[i] = left[i-1]+1;
      //   }
      //   else{
      //     left[i] = 1;
      //   }
      // }

      // int prev = 1;
      // int sum = Math.max(prev , left[len-1]);

      // for(int i = len-2 ; i >= 0 ; i--){
      //   if(ratings[i] > ratings[i+1]){
      //     prev = prev+1;
      //   }
      //   else{
      //     prev = 1;
      //   }

      //   sum += Math.max(prev , left[i]);
      // }

      // return sum;




      // approach-1 ---------------

      // int len = ratings.length;
      // if(len == 1) return 1;

      // int cnt = 1;
      // // int peak = 0;
      // int prev = 1;
      // int cand[] = new int[len];
      // cand[0] = 1;

      // for(int i = 1 ; i < len ; i++){
      //   if(ratings[i] > ratings[i-1]){
      //     cnt += prev+1;
      //     prev = cand[i-1]+1;
      //     cand[i] = prev;
      //     // peak = i;
      //   }
      //   else if(ratings[i] < ratings[i-1]){
      //     if(prev == 1){
      //       int temp = i;
      //       while(temp > 0 && cand[temp-1]-1 == cand[temp]){
      //         cnt += 1;
      //         cand[temp]++;
      //         temp--;
      //       }
            

      //       // cnt = cnt + 1 + (i-peak);
      //       // prev = 1;
      //       // continue;
      //     }

      //     cnt += 1;
      //     prev = 1;
      //   }
      //   else{
      //     cnt += 1;
      //     prev = 1;
      //     // peak = i;
      //   }
      // }
      // // if(ratings[len-1]<=ratings[len-2]){
      // //   cnt += 1;
      // // }
      // // else{
      // //   cnt+= prev+1;
      // // }

      // return cnt;
    }
}