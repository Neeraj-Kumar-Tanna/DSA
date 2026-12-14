class Solution {
    public int[] asteroidCollision(int[] asteroids) {
      int len = asteroids.length;

      Deque<Integer> q = new ArrayDeque<>();

      for(int i = 0 ; i < len ; i++){
        int val = asteroids[i];

        if(val < 0){
          boolean same = false;
          while(q.size() > 0 && q.peek() > 0){
            if(q.peek() > Math.abs(val)){
              same = true;
              break;
            }
            else if(q.peek() == Math.abs(val)){
              same = true;
              q.pop();
              break;
            }

            q.pop();
          }

          if(same) continue;

          q.push(val);
        }
        else{
          q.push(val);
        }
      }

      // for(int i = 0 ; i < len ; i++){
      //   int val = asteroids[i];
      //   boolean isEqual = false;
      //   while(q.size() > 0 && ((val^q.peek()) < 0) && (Math.abs(q.peek()) < Math.abs(val)) ){
      //     q.pop();
      //   }

      //   if(q.size() > 0 && ((q.peek()^val) < 0) && Math.abs(q.peek()) == Math.abs(val)){
      //     q.pop();
      //     continue;
      //   }

      //   if(q.size() == 0){
      //     q.push(val);
      //   }
      //   else if(q.peek() < 0 && val > 0){
      //     q.push(val);
      //   }
      //   else if((q.peek()^val) >= 0){
      //     q.push(val);
      //   }
      // }

      int[] res = new int[q.size()];
      for(int i = res.length-1 ; i >= 0 ; i--){
        res[i] = q.pop();
      }

      return res;
    }
}