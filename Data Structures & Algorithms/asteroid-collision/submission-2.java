class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n=asteroids.length;
        Deque<Integer>st=new ArrayDeque<>();
        for(int i=0;i<n;i++)
        {
            boolean destroy=false;
            while(!st.isEmpty() && st.peek()>0 && asteroids[i]<0)
            {
                int a=Math.abs(asteroids[i]);
                if(a>st.peek())
                {
                    st.pop();
                }
                else if(a==st.peek())
                {
                    st.pop();
                    destroy=true;
                    break;
                }
                else
                {
                    destroy=true;
                    break;
                }
            }
            if(!destroy)
            {
                st.push(asteroids[i]);
            }
        }
        int p=st.size();
        int []arr=new int[p];
        p=p-1;
        while(!st.isEmpty())
        {
            arr[p]=st.poll();
            p=p-1;
        }
        return arr;
    }
}