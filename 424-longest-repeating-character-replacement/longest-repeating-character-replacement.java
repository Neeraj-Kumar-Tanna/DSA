class Solution {
    public int characterReplacement(String s, int k) {
      int len = s.length();

      int st = 0;
      int end = 0;
      int max = 0;
      int res = 0;
      HashMap<Character , Integer> map = new HashMap<>();

      while(end < len){
        map.put(s.charAt(end) , map.getOrDefault(s.charAt(end) , 0)+1);
        max = Math.max(map.get(s.charAt(end)) , max);
        while(st <= end && end-st-max+1 > k){
          map.put(s.charAt(st) , map.get(s.charAt(st))-1);
          if(map.get(s.charAt(st)) == 0){
            map.remove(s.charAt(st));
          }
          max = 0;
          for(int cur : map.values()){
            max = Math.max(max , cur);
          }
          st++;
        }
        end++;
        res = Math.max(res , end - st);
      }

      return res;
    }
}