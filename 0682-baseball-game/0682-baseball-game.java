class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> st=new ArrayDeque<>();
        int n=operations.length-1;
        int i=0;
        while(i<=n){
            if(operations[i].equals("C")){
                if(!st.isEmpty()){
                    st.pop();
                }
            }else if(operations[i].equals("D")){
                if(!st.isEmpty()){
                    int temp=st.peek();
                    st.push(temp*2);

                }
            }else if(operations[i].equals("+")){
                if(st.size()>1){
                int first=st.pop();
                int second=st.pop();
                int sum=first+second;
                st.push(second);
                st.push(first);
                st.push(sum);

                }

            }else{
                int num = Integer.parseInt(operations[i]);
                st.push(num);
            }
            i++;

        }
        int sum=0;
        for(int j:st){
         sum=sum+j;
        }
        return sum;
    }
}