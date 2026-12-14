class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        HashSet<Integer> hs1=new HashSet<>();
        HashSet<Integer> hs2=new HashSet<>();
        List<Integer> li1=new ArrayList<>();
        List<Integer> li2=new ArrayList<>();
        for(int num:nums1){
            hs1.add(num);
        }
        for(int num:nums2){
            hs2.add(num);
        }
        for(int num:hs1){
            if(!hs2.contains(num)){
                li1.add(num);
            }
        }
        for(int num:hs2){
            if(!hs1.contains(num)){
                li2.add(num);
            }
        }
        List<List<Integer>> ans=new ArrayList<>();
        ans.add(li1);
        ans.add(li2);
        return ans;
    }
}