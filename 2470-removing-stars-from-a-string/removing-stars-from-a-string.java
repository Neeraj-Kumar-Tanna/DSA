class Solution {
    public String removeStars(String s) {
      Deque<Character> q = new ArrayDeque<>();
      for(int i = 0 ; i< s.length() ; i++){
        char val = s.charAt(i);
        if(val == '*'){
          if(q.size() > 0){
            q.pop();
          }
        }
        else{
          q.push(val);
        }
      }

      String res = "";
      while(q.size() > 0){
        res = q.peek() + res;
        q.pop();
      }

      return res;
    }
}