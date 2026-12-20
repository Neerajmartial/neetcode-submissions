class MinStack {
    Deque<Integer>st;
    Deque<Integer>st2;

    public MinStack() {
        st=new ArrayDeque<>();
        st2=new ArrayDeque<>();
    }
    
    public void push(int val) {
        if(st2.isEmpty() || st2.peek()>=val)
        {
            st2.push(val);
        }
        st.push(val);
    }
    
    public void pop() {
        if(st.isEmpty()) return;
        int a=st.pop();
        if(st2.peek()==a)
        {
            st2.pop();
        }
    }
    
    public int top() {
        return st.peek();
        
    }
    
    public int getMin() {
        return st2.peek();
    }
}
