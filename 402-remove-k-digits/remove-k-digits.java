class Solution {
    public String removeKdigits(String num, int k) {
      int len = num.length();
      

      // int ptr = 0;
      Deque<Character> q = new ArrayDeque<>();
      q.push(num.charAt(0));
      for(int ptr = 1 ; ptr < len ; ptr++){
        char ch = num.charAt(ptr);

        while(k > 0 && !q.isEmpty() && q.peek() > ch){
            q.pop();
            k--;
        }

        q.push(ch);
      }

      while(k > 0){
        q.pop();
        k--;
      }

      // System.out.println(q);
      StringBuilder sb = new StringBuilder();
      while(q.size() > 0){
        sb.insert(0 , q.pop());
      }

      while(sb.length() > 0 && sb.charAt(0) == '0'){
        sb.deleteCharAt(0);
      }

      if(sb.length() == 0){
        sb.append('0');
      }

      // System.out.println(sb.toString());


      return sb.toString();



      // int len = num.length();

      // StringBuilder sb = new StringBuilder(num);
      // Deque<Integer> q = new ArrayDeque<>();

      // int i = 0;
      // while(k > 0){
      //   if(isInc(sb.toString()) || sb.length() == 1) break;

      //   if(i == sb.length()-1){
      //     q.clear();
      //     i = 0;
      //   }
        

      //   if(sb.charAt(i) > sb.charAt(i+1)){
      //     boolean wh = false;
      //     while(i >= 0 && k > 0&& !q.isEmpty() && sb.charAt(q.peek()) >= sb.charAt(i)){
      //       k--;
      //       sb.deleteCharAt(q.peek());
      //       q.pop();
      //       i--;
      //       wh = true;
      //     }

      //     if(!wh){
      //       sb.deleteCharAt(i);
      //       k--;
      //     }
      //   }
      //   else{
      //     if(q.isEmpty() || sb.charAt(q.peek()) <= sb.charAt(i)){
      //       q.push(i);
      //     }
      //     i++;
      //   }

      //   System.out.println("i : " + i +  " k "+k +" str : " + sb.toString() + " : q :" + q);
      // }

      // while(k > 0){
      //   sb.deleteCharAt(sb.length() -1);
      //   k--;
      // }

      // while(sb.length() > 0 && sb.charAt(0) == '0'){
      //   sb.deleteCharAt(0);
      // }

      // if(sb.length() == 0){
      //   sb.append('0');
      // }

      // return sb.toString();












    // --------Approach#1-------------------


    //   StringBuilder sb = new StringBuilder(num);
      
    //   int ptr = 0;
    //   while(k > 0){
    //     if(isInc(sb.toString()) || sb.length() == 1) break;

        
    //     if(ptr == sb.length()-1) ptr = 0;
    //     if(sb.charAt(ptr) > sb.charAt(ptr+1)){
    //       while(ptr > 0 && sb.charAt(ptr) == sb.charAt(ptr-1)) ptr--;
    //       sb.deleteCharAt(ptr);
    //       k--;
    //     }
    //     else{
    //       ptr++;
    //     }
    //     // System.out.println("ptr : "+ ptr + " str " + sb.toString());
    //   }

    //   while(k > 0){
    //     sb.deleteCharAt(sb.length() -1);
    //     k--;
    //   }


    //   while(sb.length() > 0 && sb.charAt(0) == '0'){
    //     sb.deleteCharAt(0);
    //   }

    //   if(sb.length() == 0){
    //     sb.append('0');
    //   }

    //   return sb.toString();
    // }
    }

    private static boolean isInc(String s){
      for(int i = 0 ; i < s.length()-1 ; i++){
        if(s.charAt(i) > s.charAt(i+1)) return false;
      }

      return true;
    }
}