class Solution {
    public int findTheWinner(int n, int k) {
        // Queue<Integer> q=new LinkedList<>();
        // for(int i=1;i<=n;i++){
        //     q.offer(i);
        // }
        // while(q.size()>1){
        //     for(int i=1;i<k && q.size()>1;i++){
        //         q.offer(q.poll());
        //     }
        //     q.poll();
        // }
        // return q.poll();
        int ans=0;
        for(int i=1;i<=n;i++){
            ans=(ans+k)%i;
        }
        return ans+1;

    }
}