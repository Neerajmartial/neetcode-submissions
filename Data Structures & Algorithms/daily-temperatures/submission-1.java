class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] arr=new int[temperatures.length];
        int n=temperatures.length;
        Deque<Integer>st=new ArrayDeque<>();
        for(int i=0;i<n;i++)
        {
            while(!st.isEmpty() && temperatures[i]>temperatures[st.peek()])
            {
                arr[st.peek()]=i-st.peek();
                st.pop();
            }
            st.push(i);
        }
        while(!st.isEmpty())
        {
            arr[st.poll()]=0;
        }
        return arr;
        
    }
}
