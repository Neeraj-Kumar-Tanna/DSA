class Solution {
    public int findCenter(int[][] edges) {
      HashMap<Integer , Integer> mp = new HashMap<>();
      for(int i = 0 ; i < Math.min(3 , edges.length) ; i++){
        mp.put(edges[i][0] , mp.getOrDefault(edges[i][0] , 0)+1);
        if(mp.get(edges[i][0]) == 3) return edges[i][0];
        mp.put(edges[i][1] , mp.getOrDefault(edges[i][1] , 0)+1);
        if(mp.get(edges[i][1]) == 3) return edges[i][1];
      }

      // int val = edges[0][0];
      // int cnt = 0;
      // for(int i = 0 ;i < 3 ; i++){
      //   if(val == edges[i][0]) cnt++;
      //   else cnt--;

      //   if(cnt < 0){
      //     val = edges[i][0];
      //     cnt = 1;
      //   }

      //   if(val == edges[i][1]) cnt++;
      //   else cnt--;

      //   if(cnt < 0){
      //     val = edges[i][1];
      //     cnt = 1;
      //   }
      // }

      for (Map.Entry<Integer, Integer> entry : mp.entrySet()) {
    // System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        if(entry.getValue() == 2) return entry.getKey();
      }

      return edges[0][0];


  }
}