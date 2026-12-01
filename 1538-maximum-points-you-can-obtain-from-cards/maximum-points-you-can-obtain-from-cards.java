class Solution {
    public int maxScore(int[] cardPoints, int k) {
      int len = cardPoints.length;

      int max = 0;
      
      for(int i = 0 ; i < k ; i++){
        max += cardPoints[i];
      }
      int res = max;

      for(int i = 0 ; i < k ; i++){
        max = max - cardPoints[k-1-i] + cardPoints[len-1-i];
        res = Math.max(max , res);
      }

      return res;



      // return rec(0 , cardPoints.length-1 , k , 0 , cardPoints);
    }

    // private int rec(int st , int end ,  int k , int scr ,int[] cardpts){
    //   if(k == 0){
    //     return scr;
    //   }

    //   // System.out.println("st : "+ st + " e: "+ end + " k : "+ k);

    //   int front = rec(st+1 , end , k-1 , scr+cardpts[st] , cardpts);
    //   int back = rec(st  , end-1 , k-1 , scr+cardpts[end] , cardpts);

    //   return Math.max(front , back);
    // }
}