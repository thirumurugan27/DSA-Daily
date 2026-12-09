class Solution {
    public boolean canJump(int[] nums) {
        int mReach=0,n=nums.length;
        for(int i=0;i<n;i++){
            if(mReach<i){
                return false;
            }
            mReach=Math.max(mReach,i+nums[i]);
            if(mReach>=n)return true;
        }
        return true;
    }
}