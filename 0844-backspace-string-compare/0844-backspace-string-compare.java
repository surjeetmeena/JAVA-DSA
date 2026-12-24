class Solution {
    public boolean backspaceCompare(String s, String t) {
        Deque<Character>st1=new ArrayDeque<>();
        Deque<Character>st2=new ArrayDeque<>();

        int n=s.length()-1;
        int m=t.length()-1;
        int i=0;
        int size1=0;
        while(i<=n){
            char ch=s.charAt(i);
            if(ch=='#'&&!st1.isEmpty()){
                st1.pop();
                size1--;
            }else if(ch!='#'){
                st1.push(ch);
                size1++;
            }
            i++;
        }

        int j=0;
        int size2=0;
        while(j<=m){
           char ch1=t.charAt(j);
            if(ch1=='#'&&!st2.isEmpty()){
                st2.pop();
                size2--;
            }else if(ch1!='#'){
                st2.push(ch1);
                size2++;
            }
            j++;
        }

        if(size1!=size2){
            return false;
        }else{
            while(!st1.isEmpty()){
                if(st1.pop()!=st2.pop()){
                    return false;
                }

            }
        }
        return true;

        

    }
}