class Solution {
    boolean found = false;
    public boolean exist(char[][] board, String word) {
        int ROW = board.length;
        int COL = board[0].length;
        boolean[][] visited = new boolean[ROW][COL];

        for(int i = 0; i < ROW; i++){
            for(int j = 0; j < COL; j++){
                if(board[i][j] == word.charAt(0)){
                    dfs(board,visited, i, j,ROW, COL, word, 0);
                }
            }
        }
        return found;
    }

    public void dfs(char[][] board, boolean[][] visited, int i, int j, int ROW, int COL, String word, int index){

        if(i < 0 || i >= ROW || j < 0 || j >= COL || visited[i][j] == true){
            return;
        }

        if(index >= word.length() || word.charAt(index) != board[i][j]){
            return;
        }

        if(word.charAt(index) == board[i][j] && index == word.length() - 1){
            found |= true;
            return;
        }

        visited[i][j] = true;
        dfs(board,visited, i + 1, j,ROW, COL, word, index + 1);
        dfs(board,visited, i - 1, j,ROW, COL, word, index + 1);
        dfs(board,visited, i, j + 1,ROW, COL, word, index + 1);
        dfs(board,visited, i, j - 1,ROW, COL, word, index + 1);
        visited[i][j] = false;

    }
}
