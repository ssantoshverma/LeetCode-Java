
class Solution {
    public void solve(int[] nums,boolean[] visited,List<Integer> current,List<List<Integer>> ans){
        if(current.size()==nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }

        for(int i=0;i<nums.length;i++){

            if(visited[i]){
                continue;
            }

            // duplicate skip
            if(i>0 && nums[i]==nums[i-1] && !visited[i-1]){
                continue;
            }

            // take
            current.add(nums[i]);
            visited[i]=true;

            solve(nums,visited,current,ans);

            // backtrack
            current.remove(current.size()-1);
            visited[i]=false;
        }
    }

    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);

        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> current=new ArrayList<>();

        int n=nums.length;
        boolean[] visited=new boolean[n];

        solve(nums,visited,current,ans);

        return ans;
    }
}
