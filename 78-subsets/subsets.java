class Solution {
    public void solve(int index,List<Integer> current,List<List<Integer>> ans,int[]nums){
        if(current.size()==nums.length || index==nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }
        // pick
        current.add(nums[index]);
        solve(index+1,current,ans,nums);
        // backtrack
        current.remove(current.size()-1);
        // Not pick
        solve(index+1,current,ans,nums);
    }
    public List<List<Integer>> subsets(int[] nums) {
      List<List<Integer>> ans=new ArrayList<>();
      List<Integer> current=new ArrayList<>();
      solve(0,current,ans,nums);
      return ans;  
    }
}