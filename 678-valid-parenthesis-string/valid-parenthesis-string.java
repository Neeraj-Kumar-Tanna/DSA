class Solution {
    public boolean checkValidString(String s) {
      int len = s.length();

      int min = 0;
      int max = 0;

      for(int i = 0 ;i < len ; i++){
        if(s.charAt(i) == '('){
          min += 1;
          max += 1;
        }
        else if(s.charAt(i) == ')'){
          if(min == 0){
            max -= 1;
          }
          else{
            min -= 1;
            max -= 1;
          }
        }
        else{
          if(min > 0){
            min -= 1;
          }
          max += 1;
        }

        if(max < 0) return false;
      }

      if(min == 0) return true;

      return false;


      // approach-1------------------

      // int len = s.length();

      // int cnt = 0;
      // int stars = 0;
      // for(int i = 0 ; i < len ; i++){
      //   if(s.charAt(i) == '(') cnt++;
      //   else if(s.charAt(i) == ')') cnt--;
      //   else stars++;

      //   if(cnt < 0){
      //     if(Math.abs(cnt) > stars){
      //       return false;
      //     }
      //     else{
      //       stars += cnt;
      //       cnt = 0;
      //     }
      //   }
      // }
      
      // System.out.println(cnt + " : "+ stars );
      // return true;
    }
}