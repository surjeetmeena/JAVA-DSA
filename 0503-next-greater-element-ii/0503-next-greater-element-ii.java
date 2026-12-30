class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=nums.length-1; i>=0; i--){
            if(!st.isEmpty()&&st.peek()<=nums[i]){
                st.pop();
            }
            st.push(nums[i]);
        }
        int arr[]=new int [nums.length];
        for(int i=nums.length-1; i>=0; i--){

            while(!st.isEmpty()&&st.peek()<=nums[i]){
                st.pop();
            }
            if(st.isEmpty()){
                arr[i]=-1;
            }
            else{
                arr[i]=st.peek();
            }
            st.push(nums[i]);
        }
        return arr;
    }
}