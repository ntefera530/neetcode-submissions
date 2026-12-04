class KthLargest {

    PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    int k;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        
        for(int x: nums){
            if(minHeap.size() < k){
                minHeap.add(x);
            }
            else if(minHeap.peek() < x){
                minHeap.poll();
                minHeap.add(x);
            }

        }
    }
    
    public int add(int val) {
        if(minHeap.size() < k){
            minHeap.add(val);
        }
        else if(minHeap.peek() < val){
            minHeap.poll();
            minHeap.add(val);
        }

        return minHeap.peek();
    }
}
