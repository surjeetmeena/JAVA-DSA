class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long ans=0;
        for(int i=0; i<n; i++){
            int lo=nums[i],hi=nums[i];
            for(int j=i+1; j<n; j++){
                lo=Math.min(lo,nums[j]);
                hi=Math.max(hi,nums[j]);
                ans=ans+(hi-lo);


            }
        }
        return ans;
    }
}