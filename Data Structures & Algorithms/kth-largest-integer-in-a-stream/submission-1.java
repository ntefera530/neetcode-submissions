class KthLargest {

    ArrayList<Integer> stream;
    int k;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        stream = new ArrayList<>();
        for(int x: nums){
            stream.add(x);
        }
    }
    
    public int add(int val) {
        stream.add(val);
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int x: stream){
            maxHeap.offer(x);
        }

        for(int i = 1; i < k; i++){
            maxHeap.poll();
        }

        return maxHeap.poll();
    }
}
