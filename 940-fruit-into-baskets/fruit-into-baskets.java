class Solution {
    public int totalFruit(int[] fruits) {
      int len = fruits.length;

      HashMap<Integer , Integer> map = new HashMap<>();
      // int[][] arr = new int[2][2];
      // for(int i = 0 ; i< 2 ; i++){
      //   for(int j = 0 ; j < 2 ; j++){
      //     fruits[i][j] = -1;
      //   }
      // }

      int st = 0;
      int end = 0;
      int max = 0;
      // while(end < len){
      //   if(fruits[0][0] == -1 || fruits[1][0]==-1 || )
      // }


      while(end < len){
        if(map.size() < 2 || map.containsKey(fruits[end])){
          map.put(fruits[end] , map.getOrDefault(fruits[end] , 0)+1);
          end++;
        }
        else{
          while(true){
            map.put(fruits[st] , map.get(fruits[st])-1);
            if(map.get(fruits[st]) == 0){
              map.remove(fruits[st]);
              st++;
              break;
            }
            st++;
          }
        }

        max = Math.max(max , end-st);
      }

      return max;
    }
}