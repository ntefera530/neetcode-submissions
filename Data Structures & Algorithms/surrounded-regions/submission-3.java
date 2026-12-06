class Solution {
    public void solve(char[][] board) {
        int ROW = board.length;
        int COL = board[0].length;

        for(int i = 0; i < ROW; i++){
            for(int j = 0; j < COL; j++){
                if ((i == 0 || i == ROW - 1 || j == 0 || j == COL - 1) && board[i][j] == 'O'){
                    dfs(board, i, j, ROW, COL);
                }
            }
        }

        for(int i = 0; i < ROW; i++){
            for(int j = 0; j < COL; j++){
                if (board[i][j] == 'T'){
                    board[i][j] = 'O';
                }
                else{
                    board[i][j] = 'X';
                }
            }
        }
    }

    public void dfs(char[][] board, int i, int j, int ROW, int COL){
        if(i < 0 || i >= ROW || j < 0 || j >= COL || board[i][j] != 'O'){
            return;
        }

        board[i][j] = 'T';
        dfs(board, i + 1, j, ROW, COL);
        dfs(board, i - 1, j, ROW, COL);
        dfs(board, i, j + 1, ROW, COL);
        dfs(board, i, j - 1, ROW, COL);

    }
}
