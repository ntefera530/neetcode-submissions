class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        int[] out = new int[n];

        for(int i = 0; i < n; i++){
            if(i == 0){
                prefix[i] = nums[i];
            }
            else{
                prefix[i] = prefix[i - 1] * nums[i];
            }  
        }

        for(int i = n - 1; i >= 0; i--){
            if(i == n - 1){
                suffix[i] = nums[i];
            }
            else{
                suffix[i] = suffix[i + 1] * nums[i];
            }  
        }

        for(int i = 0; i < n; i++){
            if(i == 0){
                out[i] = suffix[i + 1];
            }
            else if(i == n - 1){
                out[i] = prefix[i - 1];
            }
            else{
                out[i] = prefix[i - 1] * suffix[i + 1];
            }  
        }

        //1  2  4  6
        //1  2  8  48
        //48 48 24 6

        return out;
    }
}  
