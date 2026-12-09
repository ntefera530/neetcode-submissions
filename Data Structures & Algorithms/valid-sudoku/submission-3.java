class Solution {
    public boolean isValidSudoku(char[][] board) {
        int ROW = board.length;
        int COL = board[0].length;

        HashMap<Integer, Set<Character>> row = new HashMap<>();
        HashMap<Integer, Set<Character>> col = new HashMap<>();
        HashMap<Integer, Set<Character>> box = new HashMap<>();
        setup(row, col, box);

        for(int i = 0; i < ROW; i++){
            for(int j = 0; j < COL; j++){
                if(board[i][j] == '.'){
                    continue;
                }
                int boxKey = (i / 3) * 3 + (j / 3);
                if(row.get(i).contains(board[i][j]) ||
                    col.get(j).contains(board[i][j]) ||
                    box.get(boxKey).contains(board[i][j])){
                        return false;
                    }

                row.get(i).add(board[i][j]);
                col.get(j).add(board[i][j]);
                box.get(boxKey).add(board[i][j]);
            }
        }
        return true;
    }

    public void setup(HashMap<Integer, Set<Character>> row, HashMap<Integer, Set<Character>> col, HashMap<Integer, Set<Character>> box){
        for(int i = 0; i < 9; i++){
            row.put(i, new HashSet<>());
            col.put(i, new HashSet<>());
            box.put(i, new HashSet<>());
        }
    }
}
