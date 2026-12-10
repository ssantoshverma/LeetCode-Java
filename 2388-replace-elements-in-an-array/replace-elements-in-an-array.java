class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
       HashMap<Integer,Integer> map=new HashMap<>();
       for(int i=0;i<nums.length;i++){
        map.put(nums[i],i);
       }
       for(int[] arr:operations){
        int oldValue=arr[0];
        int newValue=arr[1];
        int index=map.get(oldValue);
        map.put(newValue,index);
        map.remove(oldValue);
        nums[index]=newValue;
       }
       return nums;
    }
}