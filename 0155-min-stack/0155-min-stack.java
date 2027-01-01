class MinStack {
    Stack<Integer> st;
    Stack<Integer> sm;

    public MinStack() {
        st=new Stack<>();
        sm=new Stack<>();
    }
    
    public void push(int value) {
        st.push(value);
        
        if(!sm.isEmpty()&&sm.peek()>=value){
            
            sm.push(value);
        }
        if(sm.isEmpty()){
            sm.push(value);
        }
    }
    
    public void pop() {
       int remove= st.pop();
       if(!sm.isEmpty()&&sm.peek()==remove){
        sm.pop();
       }
        
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        if(sm.isEmpty()){
            return -1;
        }
        return sm.peek();
        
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