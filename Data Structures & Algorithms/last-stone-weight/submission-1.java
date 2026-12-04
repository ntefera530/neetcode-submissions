class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for(int x : stones){
            maxHeap.add(x);
        }

        while(maxHeap.size() >= 2){
            int x = maxHeap.poll();
            int y = maxHeap.poll();

            if(x == y){
                continue;
            }
            else if(x > y){
                maxHeap.add(x - y);
            }
            else{
                maxHeap.add(y - x);
            }
        }

        return (maxHeap.size() == 1) ? maxHeap.peek() : 0;
    }
}
