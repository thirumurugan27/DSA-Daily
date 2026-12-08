class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        // Brute force
        // int n=gas.length;
        // for(int i=0;i<n;i++){
        //     int tank=0;
        //     int count=0;
        //     int j=i;
        //     while(count<n){
        //         tank+=gas[j];
        //         tank-=cost[j];
        //         if(tank<0){
        //             break;
        //         }
        //         j=(j+1)%n;
        //         count++;
                
        //     }
        //     if(count==n)return i;
        // }
        // return -1;
        

        //Optimized Solution
        int tot=0,start=0,tank=0,n=gas.length;
        for(int i=0;i<n;i++){
            int dif=gas[i]-cost[i];
            tank+=dif;
            tot+=dif;
            if(tank<0){
                start=i+1;
                tank=0;
            }
            
        }
        if(tot<0) return -1;
        return start;
    }
}