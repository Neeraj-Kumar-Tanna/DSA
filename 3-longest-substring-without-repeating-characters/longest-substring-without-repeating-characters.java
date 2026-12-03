class Solution {
    public int lengthOfLongestSubstring(String s) {
      HashSet<Character> ch = new HashSet<>();
      int i = 0;
      int j = 0;
      int max = 0;
      while(j < s.length()){
        if(ch.contains(s.charAt(j))){
          ch.remove(s.charAt(i));
          i++;
        }
        else{
          ch.add(s.charAt(j));
          j++;
        }
        max = Math.max(j-i , max);
      }

      return max;
    }
}