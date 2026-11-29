class Solution {
    public String removeOuterParentheses(String s) {

      int st = 0 , end = 0;
      int cnt = 0;
      // StringBuilder sb = new StringBuilder();
      String res = "";
      while(end != s.length()){
        if(s.charAt(end) == '(') cnt++;
        else cnt--;

        if(cnt == 0){
          // System.out.println("st : " + st + " ed : " + end + "'"+s.substring(st+1 , end) + "'");
          // sb.append(s.substring(st+1 , end));
          res += s.substring(st+1 , end);
          st = end+1;
        }

        end++;
      }

      return res;












        // StringBuilder res = new StringBuilder();
        // String res = "";

        // int l = 0 , r = 0 , cnt = 0;

        // while(r < s.length()){
        //     if(s.charAt(r) == '(') cnt++;
        //     else cnt--;

        //     if(cnt == 0){
        //         // res.append(s.substring(l+1 , r));
        //         res = res + s.substring(l+1 , r);
        //         l = r+1;
        //     }
        //     r++;
        // }

        // return res;
    }
}