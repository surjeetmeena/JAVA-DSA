class Solution {
    public boolean isValid(String s) {
     Deque<Character> stack = new ArrayDeque<>();

        int n=s.length()-1;
        int i=0;
        while(i<=n){
            char ch=s.charAt(i);

            if(ch=='('||ch=='{'||ch=='['){
                stack.push(ch);
            }else{
                if(stack.isEmpty()){
                    return false;
                }
            if(ch==')'&&stack.peek()=='('||ch=='}'&&stack.peek()=='{'||ch==']'&&stack.peek()=='['){
                stack.pop();
            }else{
                return false;
            }
            }
            i++;
        }
        return stack.isEmpty();
    }
}