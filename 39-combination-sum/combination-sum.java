class Solution {
    public void solve(int[] candidates,int idx,int sum,int target,List<Integer> current,List<List<Integer>> ans){
        if(sum==target){
            ans.add(new ArrayList<>(current));
            return;
        }
         if(idx==candidates.length || sum>target){
            return;
        }
        // pick
        current.add(candidates[idx]);
        solve(candidates,idx,sum+candidates[idx],target,current,ans);
        // backtrack
        current.remove(current.size()-1);
        // skip
        solve(candidates,idx+1,sum,target,current,ans);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> current=new ArrayList<>();
        solve(candidates,0,0,target,current,ans);
        return ans;
    }
}