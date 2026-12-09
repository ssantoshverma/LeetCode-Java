class Solution {
    public boolean isSafe(int row,int col,String[][]board){
        int n=board.length;
        // 1.vertically upward in same column
        for(int i=0;i<row;i++){
            if(board[i][col].equals("Q")) return false;
        }
        // 2.left upward diagonal
        for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
            if(board[i][j].equals("Q")) return false;
        }
        // 3. right upward diagonal
        for(int i=row-1,j=col+1;i>=0 && j<n;i--,j++){
            if(board[i][j].equals("Q")) return false;
        }
        return true;
    }
    public void solve(int row,String[][] board,List<List<String>> ans){
       
        int n = board.length;

        // Base case
        if (row == n) {

            List<String> temp = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                temp.add(String.join("", board[i]));
            }

            ans.add(temp);
            return;
        }

        // Try every column
        for (int col = 0; col < n; col++) {

            if (isSafe(row, col, board)) {

                board[row][col] = "Q";

                solve(row + 1, board, ans);

                // Backtracking
                board[row][col] = ".";
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
       String[][] board=new String[n][n];
       List<List<String>> ans=new ArrayList<>();
       for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            board[i][j]=".";
        }
       } 
       solve(0,board,ans);
       return ans;
    }
}