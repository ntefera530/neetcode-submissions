class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int ROW = matrix.length - 1;
        int COL = matrix[0].length - 1;
        int row = -1;

        int low = 0;
        int high = ROW;

        while(low <= high){
            int mid = low + (high - low)/2;
            if(matrix[mid][0] <= target && target <= matrix[mid][COL]){
                row = mid;
                break;
            }
            else if(target < matrix[mid][0]){
                high = mid - 1;
            }
            else{
                low = mid +1;
            }
        }

        if(row == -1){
            return false;
        }

        low = 0;
        high = COL;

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
