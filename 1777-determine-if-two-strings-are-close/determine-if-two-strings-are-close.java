class Solution {
    public boolean closeStrings(String word1, String word2) {
      if(word1.length() != word2.length()) return false;

      int[] freq1  = new int[26];
      for(int i = 0 ; i < word1.length() ; i++){
        freq1[word1.charAt(i)-'a']++;
      }

      int[] freq2  = new int[26];
      for(int i = 0 ; i < word2.length() ; i++){
        freq2[word2.charAt(i)-'a']++;
      }

      for(int i = 0 ; i < 26 ; i++){
        if(freq1[i] == freq2[i]){
          freq1[i] = 0;
          freq2[i] = 0;
        }
      }

      // for(int i = 0 ; i < 26 ; i++){
      //   if((freq1[i] != 0 && freq2[i] == 0) || (freq2[i] != 0 && freq1[i] == 0)) return false;
      // }

      // HashMap<Integer , Integer> map1 = new HashMap<>();
      // HashMap<Integer , Integer> map2 = new HashMap<>();
      for(int i = 0 ; i < 26 ; i++){
        if((freq1[i] != 0 && freq2[i] == 0) || (freq2[i] != 0 && freq1[i] == 0)) return false;

        // if(freq1[i] != 0){
        //   map1.put(freq1[i] , map1.getOrDefault(freq1[i] , 0)+1);
        // }
        // if(freq2[i] != 0){
        //   map2.put(freq2[i] , map2.getOrDefault(freq2[i] , 0)+1);
        // }
      }

      Arrays.sort(freq1);
      Arrays.sort(freq2);

      return Arrays.equals(freq1 , freq2);


      // if(map1.size() != map2.size()) return false;

      // for(int cur : map1.keySet()){
      //   if(!map2.containsKey(cur)) return false;

      //   if(map1.get(cur) != map2.get(cur)) return false;
      // }
      // if(!map1.equals(map2)) return false; 

      // return true;

    }
}