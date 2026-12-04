class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for(int x : nums){
            if(minHeap.size() < k){
                minHeap.add(x);
            }
            else{
                if(minHeap.peek() < x){
                    minHeap.poll();
                    minHeap.add(x);
                }
            }
        }

        return minHeap.poll();
    }
}
