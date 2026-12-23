class MinStack {
    public  long min = Long.MAX_VALUE;

    public  Deque<Long> obj = new ArrayDeque<>();
    public MinStack() {

    }
    
    public void push(int val) {
      long value = val;

      if(obj.isEmpty()){
        obj.push(value);
        min = value;
      }
      else{
        if(value >= min){
          obj.push(value);
        }
        else{
          long new_val = ((2*value) - min);
          min = value;
          obj.push(new_val);
        }
      }
    }
    
    public void pop() {
      if(obj.isEmpty()) return;

      if(obj.peek() < min){
        min = (2*min - obj.peek()); 
      }

      obj.pop();

      if(obj.isEmpty()){
        min = Long.MAX_VALUE;
      }
    }
    
    public int top() {
      if(obj.isEmpty()) return -1;

      if(obj.peek() < min) return (int)min;

      long top = obj.peek();

      return (int)(top);
    }
    
    public int getMin() {
      // System.out.println(stk + "mi : "+ min);
      return (int)min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */