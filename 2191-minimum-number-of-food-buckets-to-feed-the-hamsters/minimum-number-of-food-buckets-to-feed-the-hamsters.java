class Solution {
    public int minimumBuckets(String h) {
      int len = h.length();
      
      if(len == 1){
        return h.charAt(0) == 'H' ? -1 : 0;
      }

      int prev = -1;
      int cnt = 0;

      if(h.charAt(0) == 'H'){
        if(h.charAt(1) == 'H') return -1;
        else{
          prev = 1;
          cnt++;
        }
      } 
      for(int i = 1 ; i < len-1 ; i++){
        if(h.charAt(i) == '.' || prev == i-1) continue;
        else{
          if(h.charAt(i+1) == '.'){
            prev = i+1;
            cnt++;
          } 
          else if(h.charAt(i-1) == '.'){
            prev = i-1;
            cnt++;
          } 
          else return -1;
        }
      }
      if(h.charAt(len-1) == 'H'){
        if(h.charAt(len-2) == 'H'){
          return -1;
        }
        else if(prev != len-2){
          cnt++;
        }
      }

      return cnt;
    }
}