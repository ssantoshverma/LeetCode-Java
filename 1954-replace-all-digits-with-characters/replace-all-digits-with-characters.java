class Solution {
    public String replaceDigits(String s) {
      StringBuilder ans=new StringBuilder();
      for(int i=0;i<s.length();i++){
        if(i%2==0){
            ans.append(s.charAt(i));
        }
        else{
            char c=s.charAt(i-1);
            int n=s.charAt(i)-'0';
            ans.append((char)(c+n));
        }
      }  
      return ans.toString();
    }
}