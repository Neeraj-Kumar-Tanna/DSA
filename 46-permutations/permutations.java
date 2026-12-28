class Solution {
    public List<List<Integer>> permute(int[] nums) {
      List<List<Integer>> res = new ArrayList<>();
      boolean took[] = new boolean[nums.length];
      List<Integer> li = new ArrayList<>();

      rec(0 , nums , took , li , res);

      return res;
    }

    private void rec(int ind ,int[] nums , boolean[] took , List<Integer> li ,  List<List<Integer>> res ){
      if(ind == nums.length){
        res.add(new ArrayList<>(li));
      }

      for(int i = 0 ; i < nums.length ; i++){
        if(!took[i]){
          took[i] = true;
          li.add(nums[i]);
          rec(ind+1 , nums , took , li , res);
          li.remove(ind);
          took[i] = false;
        }
      }

      return;
    }
}