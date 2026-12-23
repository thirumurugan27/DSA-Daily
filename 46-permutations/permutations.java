class Solution {
    public void solve(int[] nums,boolean[] vis,List<Integer> temp,List<List<Integer>> ans){
        if(temp.size()==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(!vis[i]){
                temp.add(nums[i]);
                vis[i]=true;

                solve(nums,vis,temp,ans);

                temp.remove(temp.size()-1);
                vis[i]=false;
            }
        }

    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans= new ArrayList<>();
        boolean[] vis=new boolean[nums.length];
        solve(nums,vis,new ArrayList<>(),ans);
        return ans;
    }
}