class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();

        int ROW = grid.length;
        int COL = grid[0].length;

        int[][] visited = new int[ROW][COL];

        for(int i = 0; i < ROW; i++){
            for(int j = 0; j < COL; j++){
                if(grid[i][j] == 0){
                    q.add(new int[]{i, j});
                }
            }
        }

        int level = 0;
        while(q.isEmpty() == false){
            int size = q.size();

            for(int i = 0; i < size; i++){
                int[] coord = q.poll();
                int x = coord[0];
                int y = coord[1];

                grid[x][y] = level;
                visited[x][y] = 1;

                if(isValid(grid, visited, x + 1, y, ROW, COL)){
                    visited[x + 1][y] = 1;
                    q.add(new int[]{x + 1, y});
                }
                if(isValid(grid, visited, x - 1, y, ROW, COL)){
                    visited[x - 1][y] = 1;
                    q.add(new int[]{x - 1, y});
                }
                if(isValid(grid, visited, x, y + 1, ROW, COL)){
                    visited[x][y + 1] = 1;
                    q.add(new int[]{x, y + 1});
                }
                if(isValid(grid, visited, x, y - 1, ROW, COL)){
                    visited[x][y - 1] = 1;
                    q.add(new int[]{x, y - 1});
                }
            }

            level++;
        }
    }

    public boolean isValid(int[][] grid, int[][] visited, int i, int j, int ROW, int COL){
        if(i < 0 || i >= ROW || j < 0 || j >= COL || grid[i][j] == -1 || grid[i][j] == 0 || visited[i][j] == 1){
            return false;
        }

        return true;
    }
}
