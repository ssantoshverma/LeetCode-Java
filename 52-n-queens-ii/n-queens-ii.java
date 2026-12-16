class Solution {
     int count=0;
    public boolean isSafe(int row,int col,char[][] board){
        int n=board.length;
        // 1.vertically upward
        for(int i=0;i<row;i++){
            if(board[i][col]=='Q') return false;
        }
        // 2. left diagonal vertically upward
        for(int i=row-1,j=col-1;j>=0&&i>=0;j--,i--){
            if(board[i][j]=='Q') return false;
        }
        // 3. right diagonal vertical
        for(int i=row-1,j=col+1;i>=0&&j<n;i--,j++){
            if(board[i][j]=='Q') return false;
        }
        return true;
    }
    public void solve(int row,char[][] board){
        int n=board.length;
        if(row==n){
            count++;
            return;
        }
        for(int j=0;j<n;j++){
            if(isSafe(row,j,board)){
                board[row][j]='Q';
                 solve(row+1,board);
            board[row][j]='.';
            }
           
        }
    }
    public int totalNQueens(int n) {
      char[][] board=new char[n][n];
      for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            board[i][j]='.';
        }
      }
      solve(0,board);  
      return count;
    }
}