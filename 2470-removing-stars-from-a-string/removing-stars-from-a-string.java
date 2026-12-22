class Solution {
    public String removeStars(String s) {
      int len = s.length();
      
      int cnt= 0;
      StringBuilder sb = new StringBuilder();

      for(int i = 0 ; i < len ; i++){
        char ch = s.charAt(i);
        if(ch == '*' && sb.length() > 0){
          sb.deleteCharAt(sb.length()-1);
        }
        else{
          sb.append(ch);
        }
      }

      // for(int i =len-1 ; i >= 0 ; i--){
      //   char ch = s.charAt(i);
      //   if(ch == '*'){
      //     cnt++;
      //   }
      //   else{
      //     if(cnt > 0) cnt--;
      //     else{
      //       sb.insert(0 , ch);
      //     }
      //   }
      // }

      return sb.toString();


      // Deque<Character> q = new ArrayDeque<>();
      // for(int i = 0 ; i< s.length() ; i++){
      //   char val = s.charAt(i);
      //   if(val == '*'){
      //     if(q.size() > 0){
      //       q.pop();
      //     }
      //   }
      //   else{
      //     q.push(val);
      //   }
      // }


      // StringBuilder sb = new StringBuilder();
      // while(q.size() > 0){
      //   sb.insert(0 , q.peek());
      //   q.pop();
      // }
      // // String res = "";
      // // while(q.size() > 0){
      // //   res = q.peek() + res;
      // //   q.pop();
      // // }

      // return sb.toString();
    }
}