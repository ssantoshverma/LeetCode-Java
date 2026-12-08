class Solution {
    public int[] arrayRankTransform(int[] arr) {
       int[] temp=arr.clone();
       Arrays.sort(temp);
       int rank=1;
       for(int i=1;i<temp.length;i++){
            if(temp[i]!=temp[i-1]){
                rank++;
            }
       }
       HashMap<Integer,Integer> map=new HashMap<>();
       for(int i=temp.length-1;i>=0;i--){
        if(map.containsKey(temp[i])){
           continue;
        }
        else{
            map.put(temp[i],rank);
            rank--;
        }
       } 
       int[] ans=new int[arr.length];
       for(int i=0;i<ans.length;i++){
        int Rank=map.get(arr[i]);
        ans[i]=Rank;
       }
       return ans;
    }
}