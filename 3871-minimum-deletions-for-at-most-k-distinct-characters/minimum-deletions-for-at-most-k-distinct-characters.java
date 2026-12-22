class Solution {
    public int minDeletion(String s, int k) {

      int[] freq = new int[26];

      for(int i = 0 ; i < s.length() ; i++){
        freq[s.charAt(i)-'a']++;
      }

      Arrays.sort(freq);
      int ptr = 25;
      while(ptr >= 0 && freq[ptr] > 0){
        ptr--;
      }

      ptr++;

      int cnt = 0;

      while(26-ptr > k){
        cnt += freq[ptr];
        ptr++;
      }

      return cnt;











      // HashMap<Character , Integer> mp = new HashMap<>();

      // for(int i = 0 ; i < s.length() ; i++){
      //   mp.put(s.charAt(i) , mp.getOrDefault(s.charAt(i) , 0)+1);
      // }

      // int cnt = 0;
      // if(mp.size() <= k) return 0;
      // else{
      //   int min = Integer.MAX_VALUE;
      //   for(Entry<Character , Integer> e : mp.entrySet()){
          
      //   }
      // }
    }
}