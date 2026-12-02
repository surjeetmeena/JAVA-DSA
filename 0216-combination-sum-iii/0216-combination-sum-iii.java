class Solution {
    public List<List<Integer>> combinationSum3(int j, int n) {
        List<List<Integer>>ans=new ArrayList<>();
        List<Integer>temp=new ArrayList<>();
        int []arr={1,2,3,4,5,6,7,8,9};
        int index=0;
        int k=j;
        solve(ans,temp,arr,index, k,n);
        return ans;
    }
    void solve(List<List<Integer>>ans,List<Integer>temp,int[]arr,int index,int k,int n){
        

        if(n==0&&k==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(n<0||k<=0||index>=arr.length){
            return ;
        }
        temp.add(arr[index]);
        solve(ans,temp,arr,index+1,k-1,n-arr[index]);
        temp.remove(temp.size()-1);
        solve(ans,temp,arr,index+1,k,n);


    }
}