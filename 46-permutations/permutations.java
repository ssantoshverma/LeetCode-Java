class Solution {
    public void solve(int[] nums,boolean[] visited,List<List<Integer>>ans,List<Integer>current){
        if(current.size()==nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(visited[i]) continue;
            current.add(nums[i]);
            visited[i]=true;
            solve(nums,visited,ans,current);
            current.remove(current.size()-1);
            visited[i]=false;
        }

    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        int n=nums.length;
        boolean[] visited=new boolean[n];
        List<Integer> current=new ArrayList<>();
        solve(nums,visited,ans,current);
        return ans;
    }
}