class Solution {
    public int maximalRectangle(char[][] matrix) {
      int row = matrix.length;
      int col = matrix[0].length;

      int nmin[][] = new int[row][col];

      //O(n^2);
      for(int i = 0 ; i < row ; i++){
        int nse = col;
        for(int j = col-1 ; j >= 0; j--){
          if(matrix[i][j] == '1'){   
            nmin[i][j] = nse;
          }
          else{   
            nmin[i][j] = j;
            nse = j;
          }
        }
      }

      int total_max = 0;

      //O(n^2 * row)
      for(int i = 0 ; i < row ; i++){
        for(int j = 0 ;j < col ; j++){
          // base cases
          if(matrix[i][j] == '0') continue;

          int colMax = nmin[i][j];
          int r = i;
          int cnt = 0;
          while(r >= 0 && nmin[r][j] >= colMax){
            cnt++;
            r--;
          }
          r = i+1;
          while(r < row && nmin[r][j] >= colMax){
            cnt++;
            r++;
          }

          int total = cnt*(colMax - j);
          total_max = Math.max(total , total_max);
        }
      }

      // for(int i = 0 ; i < row ; i++){
      //   for(int j = 0 ;j < col ; j++){
      //     System.out.print(nmin[i][j] + " ");
      //   }
      //   System.out.println();
      // }

      return total_max;
    }
}