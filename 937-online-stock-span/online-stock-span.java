class StockSpanner {
    Deque<List<Integer>> q = new ArrayDeque<>();
    int ptr = 0;

    public StockSpanner() {
        
    }
    
    public int next(int price) {
      int cnt = 0;
      
      while(!q.isEmpty() && q.peek().get(1) <= price){
        q.pop();
      }

      if(q.isEmpty()){
        cnt = ptr+1;
      }
      else{
        cnt = ptr-q.peek().get(0);
      }

      q.push(new ArrayList<>(Arrays.asList(ptr , price)));
      ptr++;

      return cnt;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */