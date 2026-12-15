class Solution {
    public void solve(int[] nums,int i,List<Integer> current,List<List<Integer>> ans){
        if(i==nums.length|| current.size()==nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }
        // while(i<nums.length-1&& nums[i]==nums[i+1]){
        //     i++;
        // }
        current.add(nums[i]);
        solve(nums,i+1,current,ans);
        current.remove(current.size()-1);
        solve(nums,i+1,current,ans);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
       Arrays.sort(nums);
       List<List<Integer>> ans=new ArrayList<>();
       List<Integer> current=new ArrayList<>();
       solve(nums,0,current,ans);
       HashSet<List> set=new HashSet<>();
       for(List<Integer> curr:ans){
            set.add(curr);
       }
       
       List<List<Integer>> solu=new ArrayList<>();
      for(List<Integer> curr:set){
        solu.add(curr);
      }
       return solu; 
    }
}