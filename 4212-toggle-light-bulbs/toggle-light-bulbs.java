class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        int[] res = new int[101];
        for(int i = 0 ; i < bulbs.size() ; i++){
          res[bulbs.get(i)] = res[bulbs.get(i)] == 0 ? 1 : 0;
        }

        List<Integer> fin = new ArrayList<>();
        for(int i = 1 ; i<=100 ; i++){
          if(res[i] == 1){
            fin.add(i);
          }
        }

        return fin;
    }
}