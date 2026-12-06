class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int ROW = heights.length;
        int COL = heights[0].length;
        int MAX = Integer.MIN_VALUE;

        boolean[][] pacific = new boolean[ROW][COL]; 
        boolean[][] atlantic = new boolean[ROW][COL];

        for(int i = 0; i < ROW; i++){
            dfs(heights, pacific, i, 0, MAX, ROW, COL);
            dfs(heights, atlantic, i, COL - 1, MAX, ROW, COL);
        }
        for(int j = 0; j < COL; j++){
            dfs(heights, pacific, 0, j, MAX, ROW, COL);
            dfs(heights, atlantic, ROW - 1, j, MAX, ROW, COL);
        }

        List<List<Integer>> out = new ArrayList<>();
        for(int i = 0; i < ROW; i++){
            for(int j = 0; j < COL; j++){
                if(pacific[i][j] == true && atlantic[i][j] == true){
                    List<Integer> pair = new ArrayList<>();
                    pair.add(i);
                    pair.add(j);
                    out.add(new ArrayList<>(pair));
                }
            }
        }

        return out;
    }

    public void dfs(int[][] heights, boolean[][] visited, int i, int j, int parent, int ROW, int COL){
        if(i < 0 || i >= ROW || j < 0 || j >= COL || heights[i][j] < parent || visited[i][j] == true){
            return;
        }

        visited[i][j] = true;

        dfs(heights, visited, i + 1, j, heights[i][j], ROW, COL);
        dfs(heights, visited, i - 1, j, heights[i][j], ROW, COL);
        dfs(heights, visited, i, j + 1, heights[i][j], ROW, COL);
        dfs(heights, visited, i, j - 1, heights[i][j], ROW, COL);
    }
}
