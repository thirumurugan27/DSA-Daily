class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();
        boolean[] vis=new boolean[n];
        dfs(0,vis,rooms);
        for(boolean x:vis){
            if(!x) return false;
        }
        return true;

    }
    public void dfs(int node,boolean[] vis,List<List<Integer>> rooms){
        vis[node]=true;
        for(int next:rooms.get(node)){
            if(!vis[next]){
                dfs(next,vis,rooms);
            }
        }
        return;
    }
}