class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        int nchars=0;
        for(char c:s.toCharArray()){
            int idx=c-'a';
            if(freq[idx]==0){
                nchars++;
            }
            freq[idx]++;
        }
        if(nchars==k || nchars<k)return 0;
        Arrays.sort(freq);
        int n=nchars;
        int ans=0;
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                n--;
                ans+=freq[i];
            }
            if(n==k)break;
        }
        return ans;
    }
}