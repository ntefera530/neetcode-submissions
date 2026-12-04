class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

        for(int[] point : points){
            int x1 = point[0];
            int y1 = point[1]; 
            int x2 = 0;
            int y2 = 0;

            //int distance = (int) Math.sqrt( Math.pow((x1 + x2), 2) + Math.pow((y1 + y2), 2));
            int distance = x1 * x1 + y1 * y1;
            //(sqrt((x1 - x2)^2 + (y1 - y2)^2))
            int[] store = new int[]{distance, point[0], point[1]};

            if(maxHeap.size() < k){
                maxHeap.add(store);
            }
            else{
                if(maxHeap.peek()[0] > distance){
                    maxHeap.poll();
                    maxHeap.add(store);
                }
            }
        }

        int[][] out = new int[maxHeap.size()][2];
        int size = maxHeap.size();
        for(int i = 0; i < size; i++){
            int[] sorted = maxHeap.poll();
            out[i][0] = sorted[1];
            out[i][1] = sorted[2];
        }
        return out;

    }
}
