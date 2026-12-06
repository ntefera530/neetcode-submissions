class Solution {
    public int orangesRotting(int[][] grid) {

        int[] dx = new int[]{1, -1, 0, 0};
        int[] dy = new int[]{0, 0, 1, -1};

        int ROW = grid.length;
        int COL = grid[0].length;

        Queue<int[]> q = new LinkedList<>();

        int fresh = 0;

        for(int i = 0; i < ROW; i++){
            for(int j = 0; j < COL; j++){
                if(grid[i][j] == 2){
                    q.add(new int[]{i, j});
                }
                if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }

        int level = 0;
        
        while(!q.isEmpty() && fresh > 0){
            int size = q.size();

            for(int i = 0; i < size; i++){
                int[] coord = q.poll();
                int x = coord[0];
                int y = coord[1];

                for(int j = 0; j < 4; j++){
                    int newX = x + dx[j];
                    int newY = y + dy[j];

                    if(isValid(grid, newX, newY, ROW, COL)){
                        grid[newX][newY] = 2;
                        fresh--;
                        q.add(new int[]{newX, newY});
                    }
                }

            }

            level++;
        }

        return (fresh == 0) ? level : -1;
    }

    public boolean isValid(int[][] grid, int x, int y, int ROW, int COL){
        if(x < 0 || x >= ROW || y < 0 || y >= COL || grid[x][y] != 1){
            return false;
        }

        return true;
    }
}
