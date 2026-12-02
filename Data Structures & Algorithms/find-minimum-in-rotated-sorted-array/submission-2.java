class Solution {
    public int findMin(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        int out = nums[0];

        while(low <= high){
            if(nums[low] < nums[high]){
                out = Math.min(nums[low], out);
                break;
            }

            int mid = low + (high - low)/2;
            out = Math.min(nums[mid], out);
            if(nums[low] <= nums[mid]){
                
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }

        return out;
    }
}
