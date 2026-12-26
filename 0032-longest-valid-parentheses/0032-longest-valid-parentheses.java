class Solution {
    public int longestValidParentheses(String s) {
        Deque<Integer>st=new ArrayDeque<>();
        int length=0;
        st.push(-1);
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            if(ch==')'){
                st.pop();
                if(!st.isEmpty()){
                    length=Math.max(length,i-st.peek());
                }else{

                st.push(i);
                }
            }else{
                st.push(i);
            }
        }
        return length;
    }
}