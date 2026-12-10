class Solution {
    public boolean isSafe(int row,int col,char[][] board){
        int n=board.length;
        // 1.check vertically upward
        for(int i=0;i<row;i++){
            if(board[i][col]=='Q') return false;
        }
        // 2.check for left upper diagonal
        for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
            if(board[i][j]=='Q') return false;
        }
        // 3. check for right upper diagonal
        for(int i=row-1,j=col+1;i>=0 && j<n;i--,j++){
            if(board[i][j]=='Q') return false;
        }
        return true;
    }
    public void solve(int row,char[][] board,List<List<String>> ans){
        int n=board.length;
        if(row==n){
            List<String> temp=new ArrayList<>();
            for(int i=0;i<n;i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
        }
        for(int j=0;j<n;j++){
            if(isSafe(row,j,board)){
                board[row][j]='Q';
                solve(row+1,board,ans);
                board[row][j]='.';
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans=new ArrayList<>();
        char[][] board=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='.';
            }
        }
        solve(0,board,ans);
        return ans;
    }
}