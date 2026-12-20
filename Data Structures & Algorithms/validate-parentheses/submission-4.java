class Solution {
    public boolean isValid(String s) {
        Deque<Character>st=new ArrayDeque<>();
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='('|| s.charAt(i)=='{' || s.charAt(i)=='[')
            {
                st.push(s.charAt(i));
            }
            else
            {
                if(st.isEmpty())
                {
                    return false;
                }
                char ch=st.pop();
                if(s.charAt(i)==')' && ch!='(' || s.charAt(i)=='}' && ch!='{' ||                      s.charAt(i)==']' && ch!='[')
                {
                    return false;
                }
            }
        }
        if(!st.isEmpty())
            return false;
        return true;
    }
}
