class Solution {
    public int evalRPN(String[] tokens) {
        int n=tokens.length;
        Deque<Integer>st=new ArrayDeque<>();
        for(int i=0;i<n;i++)
        {
            if(tokens[i].equals("+"))
            {
                int a=st.pop();
                int b=st.pop();
                int c=a+b;
                st.push(c);
            }
            else if(tokens[i].equals("-"))
            {
                int a=st.pop();
                int b=st.pop();
                int c=b-a;
                st.push(c);
            }
            else if(tokens[i].equals("*"))
            {
                int a=st.pop();
                int b=st.pop();
                int c=a*b;
                st.push(c);
            }
            else if(tokens[i].equals("/"))
            {
                int a=st.pop();
                int b=st.pop();
                int c=b/a;
                st.push(c);
            }
            else
            {
                int a=Integer.parseInt(tokens[i]);
                st.push(a);
            }
        }
        return st.peek();
        
    }
}
