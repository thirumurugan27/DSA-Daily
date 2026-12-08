class Solution {
    public int maxProduct(int[] nums) {
        int max=Integer.MIN_VALUE,n=nums.length;
        for(int i=0;i<n;i++){
            int mul=1;
            for(int j=i;j<n;j++){
                mul*=nums[j];
                max=Math.max(max,mul);
                if(nums[j]==0) break;
            }
            
        }
        return max;
    }
}