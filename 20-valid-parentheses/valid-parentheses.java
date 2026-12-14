class Solution {
    public boolean isValid(String s) {
      Deque<Character> stk = new ArrayDeque<>();
      for(int i = 0 ; i < s.length() ; i++){
        char ch = s.charAt(i);
        if(ch == '(' || ch == '{' || ch == '['){
          stk.push(ch);
        }
        else{
          if(stk.size() == 0) return false;
          char prev = stk.pop();
          if((Math.abs(prev-ch) > 2)){
            return false;
          }
        }
      }


      return (stk.size() == 0);
    }
}