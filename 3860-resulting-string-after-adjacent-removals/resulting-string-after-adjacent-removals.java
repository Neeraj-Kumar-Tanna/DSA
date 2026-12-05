class Solution {
    public String resultingString(String s) {

      StringBuilder sb = new StringBuilder();

      for(int i = 0 ; i < s.length() ; i++){
        char ch = s.charAt(i);

        if(sb.length() > 0){
          char prev = sb.charAt(sb.length()-1);

          if(Math.abs(prev-ch) == 1 ||
          (ch == 'a' && prev == 'z') ||
          (ch == 'z' && prev == 'a')){
            sb.deleteCharAt(sb.length()-1);
            continue;
          }
        }

        sb.append(ch);
      }

      return sb.toString();
      
      // int ind = 0;
      // while(s.length() >= 2 && ind < s.length()-1){

      //   if((Math.abs(s.charAt(ind)-s.charAt(ind+1)) == 1 )|| (s.charAt(ind) == 'a' && s.charAt(ind+1) == 'z') || (s.charAt(ind) == 'z' && s.charAt(ind+1) == 'a')){
      //     if(ind == 0){
      //       s = s.substring(ind+2 , s.length());
      //       ind = 0;
      //     }
      //     else if(ind == s.length()-2){
      //       s = s.substring(0 , ind);
      //       ind--;
      //     }
      //     else{
      //       s = s.substring( 0 , ind) + s.substring(ind+2 , s.length());
      //       ind--;
      //     }
      //   }
      //   else{
      //     ind++;
      //   } 
      // }

      // return sb.;
    }
}