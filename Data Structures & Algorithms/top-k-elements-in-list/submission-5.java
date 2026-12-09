class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        HashMap<Integer,Integer> countMap = new HashMap<>();
        for(int x : nums){
            countMap.put(x, countMap.getOrDefault(x, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : countMap.entrySet()) {
            if(minHeap.size() < k){
                minHeap.add(new int[]{entry.getValue(), entry.getKey()});
            }
            else if(minHeap.peek()[0] < entry.getValue()){
                minHeap.poll();
                minHeap.add(new int[]{entry.getValue(), entry.getKey()});
            }
        }

        int[] out = new int[k];
        for(int i = 0; i < k; i++){
            out[i] = minHeap.poll()[1];
        }
        return out;
    }
}
