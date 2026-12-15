class Solution {
    public int equalPairs(int[][] grid) {
        Map<String,Integer> hs1=new HashMap<>();
        Map<String,Integer> hs2=new HashMap<>();
        int ans=0;
        for(int i=0;i<grid.length;i++){
            String row="",col="";
            for(int j=0;j<grid[0].length;j++){
                row+=String.valueOf(grid[i][j])+"+";
                col+=String.valueOf(grid[j][i])+"+";
            }
            hs1.put(row,hs1.getOrDefault(row,0)+1);
            hs2.put(col,hs2.getOrDefault(col,0)+1);
        }
        for(String s:hs1.keySet()){
            if(hs2.containsKey(s)){
                ans+=hs1.get(s)*hs2.get(s);
            }
        }
        return ans;
    }
}