class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int ROW = matrix.length - 1;
        int COL = matrix[0].length - 1;
        int row = -1;

        for(int i = 0; i <= ROW; i++){
            if(matrix[i][0] <= target && target <= matrix[i][COL]){
                row = i;
            }
        }

        if(row == -1){
            return false;
        }

        int low = 0;
        int high = COL;

        while(low <= high){
            int mid = low + (high - low)/2;

            if(target == matrix[row][mid]){
                return true;
            }
            else if(target < matrix[row][mid]){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }

        }

        return false;
    }
}
