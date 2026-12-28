class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int arr[] = new int[n];
        Deque<Integer> st=new ArrayDeque<>();
        for (int i = 0; i < temperatures.length; i++) {
            
            while(!st.isEmpty()&&temperatures[i]>temperatures[st.peek()]){
                int pre=st.pop();
                arr[pre]=i-pre;


            }
            st.push(i);
        }
        return arr;
    }
}