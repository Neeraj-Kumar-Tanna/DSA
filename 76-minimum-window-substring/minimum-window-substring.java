class Solution {
    public String minWindow(String s, String t) {
      if(s.length() < t.length()){
        return "";
      }
      int len = s.length();

      int[] freq = new int[256];
      boolean[] has = new boolean[256];
      for(int i = 0 ; i < t.length() ; i++){
        freq[t.charAt(i)]++;
        has[t.charAt(i)] = true;
      }

      int st = 0 , end = 0;
      int cnt = 0;
      int stInd = -1 , leng = s.length();

      while(end < len){
        char ch = s.charAt(end);

        if(freq[ch] > 0){
          cnt++;
        }
        freq[ch]--;

        while(st <= end && cnt == t.length()){
          char chSt = s.charAt(st);
          if(leng >= end-st+1){
            stInd = st;
            leng = end-st+1;
          }

          freq[chSt]++;
          if(has[chSt] == true && freq[chSt] > 0){
            cnt--;
          }
          st++;
        }

        end++;
      }

      return stInd == -1 ? "" : s.substring(stInd , stInd+leng);






    //   String res = "";
    //   if(t.length() > s.length()) return "";

    //   int freqCap[] = new int[26];
    //   int freqSml[] = new int[26];
    //   for(int i = 0 ; i< t.length() ; i++){
    //     char ch = t.charAt(i);
    //     if('a' <= ch && ch <= 'z'){
    //       freqSml[ch-'a']++;
    //     }
    //     else{
    //       freqCap[t.charAt(i)-'A']++;
    //     }
    //   }
      
    //   int Cap[] = new int[26];
    //   int Sml[] = new int[26];
    //   int st = 0 , end = 0;


    //   while(end < s.length()){
    //     char ch = s.charAt(end);
    //     if('a' <= ch && ch <= 'z' && freqSml[ch-'a'] != 0){
    //       Sml[ch-'a']++;
    //     }
    //     else if(freqCap[ch-'A'] != 0){
    //       Cap[t.charAt(i)-'A']++;
    //     }

    //     if(valid){
    //       if(res.length() > end-st+1){
    //         res = s.substring(st , end+1);
    //       }

    //       st++;
    //       while()
    //     }
    //   }




    //   while(end < s.length()){
    //     char ch = s.charAt(end);
    //     if('a' <= ch <= 'z'){
    //       Sml[ch-'a']++;
    //     }
    //     else{
    //       Cap[t.charAt(i)-'A']++;
    //     }

    //     while(st < end && freq[s.charAt(st)-'A'] > freqT[s.charAt(st)-'A']){
    //       freq[s.charAt(st)-'A']--;
    //       st++;
    //     }

    //     if(end-st+1 < res.length() && check(freq , freqT)){
    //       res = s.substring(st , end+1);
    //     }

    //     end++;
    //   }

    //   return res;
    // }

    // private boolean check(int[] Cap , int[] Sml , int[] freqCap , int[] freqSml){
    //   for(int i = 0 ; i < 26 ; i++){
    //     if(freqSml[i] > Sml[i]) return false;
    //     if(freqCap[i] > Cap[i]) return false;
    //   }

    //   return true;
    }
}