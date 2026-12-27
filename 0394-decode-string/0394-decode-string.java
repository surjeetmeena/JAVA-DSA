class Solution {
    public String decodeString(String s) {
        Deque<Integer>countStack=new ArrayDeque<>();
        Deque<StringBuilder>ss=new ArrayDeque<>();
        int num=0;
        StringBuilder curr=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                num=num*10+(ch-'0');
            }
            else if(ch=='['){
                countStack.push(num);
                ss.push(curr);
                num=0;
                curr=new StringBuilder();
            }
            else if(ch==']'){
                int repet=countStack.pop();
                StringBuilder pre=ss.pop();
                for(int i=1; i<=repet; i++){
                    pre.append(curr);
                }
                curr=pre;

            }
            else{
                curr.append(ch);
            }
        }
        return curr.toString();
    }
}