class Solution {
    public String removeDuplicates(String s) {
        Deque<Character>st=new ArrayDeque<>();
        for(char ch:s.toCharArray()){
            if(!st.isEmpty()){
                if(st.peek()==ch){
                    st.pop();
                }else{
                    st.push(ch);
                }
            }else{
                st.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder();

        // 1. Jab tak stack khali na ho, ek-ek character nikal kar sb mein daalo
        while (!st.isEmpty()) {
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}