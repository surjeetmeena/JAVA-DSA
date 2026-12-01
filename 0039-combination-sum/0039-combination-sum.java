class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        //Arrays.sort(nums);//i solved it at once
        int index=0;
        List<List<Integer>>ans=new ArrayList<>();
        List<Integer>temp=new ArrayList<>();
        solve(ans,temp,nums,target,index);
        return ans;
    }
        void solve(List<List<Integer>>ans,List<Integer>temp,int[]nums,int target,int index){
            if(target==0){
                ans.add(new ArrayList<>(temp));
                return;
            }
            if(target<0||index>nums.length-1){
                return ;
            }
            temp.add(nums[index]);
             solve(ans,temp,nums,target-nums[index],index);
             temp.remove(temp.size()-1);
            // while(index+1<nums.length&&nums[index]==nums[index+1]){
             //   index++; isme ye karne ki jarurat nahi isme distict allement diye h
            // }
             solve(ans,temp,nums,target,index+1);




        }
}