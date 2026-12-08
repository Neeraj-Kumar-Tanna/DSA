class Solution {
    public int numberOfSubstrings(String s) {
        int len = s.length();

        int st = 0 , end = 0;
        int[] freq = new int[3];
        int res= 0;

        while(end < len){
          freq[s.charAt(end)-'a']++;
          while(st <= end && valid(freq)){
            res += len-end;
            freq[s.charAt(st)-'a']--;
            st++;
          }

          end++;
        }

        return res;
    }

    private boolean valid(int[] freq){
      if(freq[0] > 0 && freq[1] > 0 && freq[2] > 0){
        return true;
      }

      return false;
    }
}