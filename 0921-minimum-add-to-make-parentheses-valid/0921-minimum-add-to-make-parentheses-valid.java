class Solution {
    public int minAddToMakeValid(String s) {
        Deque<Character>st=new ArrayDeque<>();
        for(char ch:s.toCharArray()){
            if(ch=='('){
                st.push(ch);
            }else{
                if(!st.isEmpty()&&st.peek()=='('){
                    st.pop();
                }else{
                    st.push(ch);
                }
            }
        }
        return st.size();
    }
}