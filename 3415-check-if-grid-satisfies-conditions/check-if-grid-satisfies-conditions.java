class Solution {
    public boolean satisfiesConditions(int[][] grid) {
      // if(grid.length == 1){
      //   for(int i = 0 ; i < grid[0].length -1 ; i++){
      //     if(grid[0][i] == grid[0][i+1]) return false;
      //   }
      //   return true;
      // }

      for(int i = 0 ; i < grid[0].length ; i++){
        for(int j = 1 ; j < grid.length ; j++){
          if(grid[0][i] != grid[j][i]) return false;
        }
      }

      for(int i = 0 ; i < grid[0].length-1; i++){
        if(grid[0][i] == grid[0][i+1]) return false;
      }

      return true;
    }
}