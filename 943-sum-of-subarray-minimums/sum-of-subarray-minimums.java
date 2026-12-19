class Solution {
  public int sumSubarrayMins(int[] arr) {
    int len= arr.length;
    long sum = 0;
    int mod = 1000000007;
    
    //next Greater element
    Deque<Integer> q = new ArrayDeque<>();
    int[] nse = new int[len];
    for(int i = len-1; i >= 0 ;i--){
      while(q.size() != 0 && arr[q.peek()] >= arr[i]){
        q.pop();
      }
      nse[i] = q.size() == 0 ? len : q.peek();
      q.push(i);
    }

    // prev smaller element 
    Deque<Integer> q2 = new ArrayDeque<>();
    int[] pse = new int[len];
    for(int i = 0 ; i < len ; i++){
      while(q2.size() != 0 && arr[q2.peek()] > arr[i] ){
        q2.pop();
      }
      pse[i] = q2.size() == 0 ? -1 : q2.peek();
      q2.push(i);
    }

    for(int i = 0 ; i< len ; i++){
      sum = (sum + ((long)(i-pse[i])*(nse[i]-i)*arr[i])%mod)%mod;
    }

    return (int)sum;
  }
}