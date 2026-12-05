class Solution {
    public int numIslands(char[][] grid) {
        int ROW = grid.length;
        int COL = grid[0].length;
        int islands = 0;

        boolean[][] visited = new boolean[ROW][COL];

        for(int i = 0; i < ROW; i++){
            for(int j = 0; j < COL; j++){
                if(grid[i][j] == '1' && visited[i][j] == false){
                    dfs(grid, i, j, ROW, COL, visited);
                    islands++;
                }
            }
        }

        return islands;
    }

    public void dfs(char[][] grid, int i, int j, int ROW, int COL, boolean[][] visited){
        if(i < 0 || i >= ROW || j < 0 || j >= COL || grid[i][j] == '0' || visited[i][j] == true){
            return;
        }

        visited[i][j] = true;
        dfs(grid, i + 1, j, ROW, COL, visited);
        dfs(grid, i - 1, j, ROW, COL, visited);
        dfs(grid, i, j + 1, ROW, COL, visited);
        dfs(grid, i, j - 1, ROW, COL, visited);

    }
}
