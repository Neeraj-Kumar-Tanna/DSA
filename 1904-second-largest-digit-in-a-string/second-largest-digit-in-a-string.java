class Solution {
    public int secondHighest(String s) {
        int f = -1;
        int se = -1;
        for(int i = 0 ; i< s.length() ; i++){
          char ch = s.charAt(i);
          if(ch < '0' || ch > '9')continue;
          if((s.charAt(i)-'0') > f){
            se = f;
            f = s.charAt(i)-'0';
          }
          else if((s.charAt(i)-'0') > se && (s.charAt(i)-'0') != f){
            se = s.charAt(i)-'0';
          }
        }

        return se;
    }
}