class Solution {
    public int findDuplicate(int[] nums) {
        int slow = 0;
        int fast = 0;

        do{
            slow = nums[slow];
            fast = nums[nums[fast]];            
        }while(slow != fast);

        System.out.println(slow)
;
        int slow2 = 0;
        while(slow2 != slow){
            slow2 = nums[slow2];
            slow = nums[slow];
        }

        return slow2;
    }
}
