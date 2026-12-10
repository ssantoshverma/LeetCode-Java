class Solution {
    public void solve(int[] nums,List<Integer> current,boolean[] visited,List<List<Integer>> ans){
        if(current.size()==nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(visited[i]) continue;
            visited[i]=true;
            current.add(nums[i]);
            solve(nums,current,visited,ans);
            current.remove(current.size()-1);
            visited[i]=false;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
      List<List<Integer>> ans=new ArrayList<>();
      List<Integer> current=new ArrayList<>();
      int n=nums.length;
      boolean[] visited=new boolean[n];
      solve(nums,current,visited,ans);
      return ans;  
    }
}