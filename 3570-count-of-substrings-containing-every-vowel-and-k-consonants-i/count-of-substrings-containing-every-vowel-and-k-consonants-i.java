class Solution {
    public int countOfSubstrings(String word, int k) {
      // int len = word.length();

      // int p1 = 0; int p2 = 0;
      // HashMap<Character , Integer> mp = new HashMap<>();
      // mp.put('a' , 0);
      // mp.put('e' , 0);
      // mp.put('i' , 0);
      // mp.put('o' , 0);
      // mp.put('u' , 0);
      // mp.put('x' , 0);
      // int cnt = 0;

      // while(p2 < len){
      //   char ch = word.charAt(p2);

      //   if(vowel(ch)){
      //     mp.put(ch , mp.getOrDefault(ch , 0)+1);
      //   }
      //   else{
      //     mp.put('x' , mp.getOrDefault('x' , 0)+1);
      //   }

      //   p2++;

      //   if(valid(mp)){

      //     if(mp.get('x') > k){

      //       while(p1 < p2 && mp.get('x') > k){
      //         char val = word.charAt(p1);

      //         if(!vowel(val)){
      //           mp.put('x' , mp.get('x')-1);
      //         }
      //         else{
      //           mp.put(val , mp.get(val)-1);
      //         }
      //         p1++;
      //       }

      //       if(valid(mp)){
      //         cnt++;
      //       }
      //     }
      //     else if(mp.get('x') == k){
      //       if(k != 0) cnt++;
      //       else{

      //       }
      //     }
      //   }
      // }

      // // System.out.println(mp.get('x'));

      // while(p1 < len && valid(mp) && mp.get('x') >= k){
      //   char ch = word.charAt(p1);
      //   if(vowel(ch)){
      //     mp.put(ch , mp.get(ch)-1);
      //   }
      //   else{
      //     mp.put('x' , mp.get('x')-1);
      //   }

      //   if(valid(mp) && mp.get('x') == k){
      //     cnt++;
      //     System.out.println(mp.get('x') + " p1 : " + p1);
      //   }
      //   p1++;
      // }

      // return cnt;


      // Approach-----Brute-Force - O(n^2) ------
      int len = word.length();

      int cnt = 0;

      for(int i = 0 ; i < len ; i++){
        HashMap<Character ,Integer> mp = new HashMap<>();
        mp.put('a' , 0);
        mp.put('e' , 0);
        mp.put('i' , 0);
        mp.put('o' , 0);
        mp.put('u' , 0);
        mp.put('x' , 0);
        for(int j = i ; j < len ; j++){
          char ch = word.charAt(j);
          if(vowel(ch)){
            mp.put(ch , mp.get(ch)+1);
          }
          else{
            mp.put('x' , mp.get('x')+1);
          }

          if(valid(mp)){
            if(mp.get('x') == k) cnt++;
            else if(mp.get('x') > k) break;
          }
        }
      }

      return cnt;

    }

    private boolean vowel(char ch){
      if(ch == 'a' ||
      ch == 'e' ||
      ch == 'i' || 
      ch == 'o' ||
      ch == 'u') return true;

      return false;
    }

    private boolean valid(HashMap<Character , Integer> mp){
      if(mp.get('a') > 0 && 
      mp.get('e') > 0 &&
      mp.get('i') > 0 &&
      mp.get('o') > 0 && 
      mp.get('u') > 0) return true;

      return false;
    }
}