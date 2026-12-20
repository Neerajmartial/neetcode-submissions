class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer>st=new ArrayDeque<>();
        int n=operations.length;
        for(int i=0;i<n;i++)
        {
            if(!operations[i].equals("+") &&
                !operations[i].equals("C") &&
                !operations[i].equals("D"))
            {
                int a=Integer.parseInt(operations[i]);
                st.push(a);
            }
            else if(operations[i].equals("+"))
            {
                int a=st.pop();
                int b=st.pop();
                int c=a+b;
                st.push(b);
                st.push(a);
                st.push(c);
            }
            else if(operations[i].equals("C"))
            {
                st.pop();
            }
            else if(operations[i].equals("D"))
            {
                int b=st.pop();
                int c=b*2;
                st.push(b);
                st.push(c);
            }
        }
        int sum=0;
        while(!st.isEmpty())
        {
            sum+=st.pop();
        }
        return sum;
        
    }
}