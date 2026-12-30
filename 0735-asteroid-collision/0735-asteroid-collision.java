class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=0; i<asteroids.length; i++){
        boolean ast=true;
            
            while(!st.isEmpty()&&st.peek()>0&&asteroids[i]<0){
                if(st.peek()<-(asteroids[i])){
                    st.pop();
                }else if(st.peek()==-(asteroids[i])){
                    st.pop();
                    ast=false;
                    break;
                }else{
                    ast=false;
                    break;
                }
                
            }
            if(ast){

            st.push(asteroids[i]);
            }

        }
        int n=st.size();
        int arr[]=new int[n];
        for(int i=n-1; i>=0; i--){
            arr[i]=st.pop();
        }
        return arr;
    }
}