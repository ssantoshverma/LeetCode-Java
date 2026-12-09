class Solution {
    public void solve(int[] nums,List<Integer>current,boolean[] taken,List<List<Integer>>ans){
        if(current.size()==nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(taken[i]) continue;
            current.add(nums[i]);
            taken[i]=true;
            solve(nums,current,taken,ans);
            current.remove(current.size()-1);
            taken[i]=false;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> current=new ArrayList<>();
        int n=nums.length;
        boolean[] taken=new boolean[n];
        solve(nums,current,taken,ans);
        return ans;
    }
}