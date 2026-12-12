class Solution {
    public long maxProduct(int[] nums) {
        Long max1=0L,max2=0L;
        for(int n:nums){
            Long num=Math.abs((long)n);
            if(num>=max1){
                max2=max1;
                max1=num;
            }else if(num>max2){
                max2=num;
            }
        }
        return 100000L * max1 * max2;
    }
}