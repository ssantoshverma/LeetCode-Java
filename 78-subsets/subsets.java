class Solution {
    public void solve(int[] nums,int i,List<Integer> current,List<List<Integer>> ans){
        if(i==nums.length|| current.size()==nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }
       current.add(nums[i]);
       solve(nums,i+1,current,ans);
       current.remove(current.size()-1);
       solve(nums,i+1,current,ans);
    }
    public List<List<Integer>> subsets(int[] nums) {
      List<List<Integer>> ans=new ArrayList<>();
      List<Integer> current=new ArrayList<>();
      int n=nums.length;
    //   boolean[] visited=new boolean[n];
      solve(nums,0,current,ans);
      return ans;  
    }
}