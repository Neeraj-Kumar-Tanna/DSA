class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
      List<List<Integer>> res = new ArrayList<>();
      HashSet<Integer> set1 = new HashSet<>();
      for(int i = 0 ; i < nums1.length ; i++){
        set1.add(nums1[i]);
      }

      HashSet<Integer> set2 = new HashSet<>();
      for(int i = 0 ; i < nums2.length ; i++){
        set2.add(nums2[i]);
      }

      List<Integer> res1 = new ArrayList<>();
      for(int cur : set1){
        if(!set2.contains(cur)){
          res1.add(cur);
        }
      }
      List<Integer> res2 = new ArrayList<>();
      for(int cur : set2){
        if(!set1.contains(cur)){
          res2.add(cur);
        }
      }

      res.add(res1);
      res.add(res2);

      return res;
    }
}