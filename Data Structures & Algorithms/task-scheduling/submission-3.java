class Solution {
    public int leastInterval(char[] tasks, int n) {

        HashMap<Character, Integer> map = new HashMap<>();
        PriorityQueue<Task> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b.count, a.count));
        Queue<Task> cooldownQ = new LinkedList<>();
        int time = 0;

        for(char c : tasks){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // Keys and values
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            Character name = entry.getKey();
            Integer count = entry.getValue();
            Task task = new Task(name, 1, count);
            maxHeap.add(task);
        }

        while(maxHeap.size() > 0 || !cooldownQ.isEmpty()){

            if(maxHeap.size() > 0){
                Task current = maxHeap.poll();
                current.count -= 1;
                current.startTime = time;

                if(current.count > 0){
                    cooldownQ.offer(current);
                }                
            }

            if(!cooldownQ.isEmpty()){
                Task last = cooldownQ.peek();
                if(last.startTime + n == time){
                    maxHeap.add(cooldownQ.poll());
                }
            }

            time += 1;
        }

        


        return time;
    }

    public class Task{

        Character name;
        int startTime;
        int count;

        public Task(Character name, int startTime, int count){
            this.name = name;
            this.startTime = startTime;
            this.count = count;
        }

    }
}
