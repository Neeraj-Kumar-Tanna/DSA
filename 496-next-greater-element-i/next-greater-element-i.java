class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
      Deque<Integer> q = new ArrayDeque<>();
      int[] res = new int[nums1.length];
      for(int i = nums2.length-1 ; i >= 0 ; i--){
        int val = nums2[i];
        int ans = -1;
        if(q.size() > 0 && val < q.peek()){
          //ans : q.peak();
          ans = q.peek();
        }
        else{
          while(q.size() > 0 && val >= q.peek()){
            q.pop();
          }
          if(q.size() > 0) ans = q.peek();
        }
        q.push(val);

        for(int j = 0 ; j < nums1.length ; j++){
          if(val == nums1[j]){
            res[j] = ans;
            break;
          }
        }
      }

      return res;


      // int len1 = nums1.length;
      // int len2 = nums2.length;

      // int[] res = new int[len1];
      // for(int i = 0 ; i < len1 ; i++){
      //   int val = nums1[i];
      //   int j = 0;
      //   for(j = 0 ; j < len2 ; j++){
      //     if(nums2[j] == val) break;
      //   }

      //   while(j < len2){
      //     if(nums2[j] > val){
      //       res[i] = nums2[j];
      //       break;
      //     }
      //     j++;
      //   }

      //   if(j == len2){
      //     res[i] = -1;
      //   }
      // }

      // return res;
    }
}