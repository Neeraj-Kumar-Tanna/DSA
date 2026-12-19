class Solution {
    public boolean isPrefixString(String s, String[] words) {
      int len = words.length;
      int slen = s.length();

      int ptr = 0;
      for(int i = 0 ; i < len ; i++){
        for(int j = 0 ; j < words[i].length() ; j++){
          if(s.charAt(ptr) == words[i].charAt(j)){
            ptr++;
          }
          else{
            // System.out.println("hello");
            return false;
          }

          if(ptr == slen){
            if(j == words[i].length()-1) return true;
            else return false;
          }
        }
      }

      return false;
      // for(int i = 0 ; i < len ; i++){
      //   int sublen = words[i].length;

      //   if( slen-ptr >=  ){

      //   }
      //   if(ptr >= s.length()){
      //     return true;
      //   }
      // }
      // return false;
    }
}