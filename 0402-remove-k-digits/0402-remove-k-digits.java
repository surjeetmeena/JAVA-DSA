class Solution {
    public String removeKdigits(String num, int k) {
        Deque<Character>st=new ArrayDeque<>();
        for(int i=0; i<num.length(); i++){
            char ch=num.charAt(i);
            while(!st.isEmpty()&&st.peek()>ch&&k!=0){
                st.pop();
                k--;
            }
            if(st.isEmpty()&&ch=='0'){
                continue;
            }else{

              st.push(ch);
            }
        }
        while(k!=0&&!st.isEmpty()){
            st.pop();
            k--;
        }
        if(st.isEmpty()){
            return "0";
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}