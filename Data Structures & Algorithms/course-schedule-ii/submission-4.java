class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<Integer> order = new ArrayList<>();

        int[] indegree = new int[numCourses];

        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < numCourses; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] pre : prerequisites){
            indegree[pre[0]]++;
            graph.get(pre[1]).add(pre[0]);
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < indegree.length; i++){
            if(indegree[i] == 0){
               q.add(i); 
               order.add(i);
            }
        }

        while(q.isEmpty() == false){

            int node = q.poll();

            for(int nei : graph.get(node)){
                indegree[nei]--;
                if(indegree[nei] == 0){
                    q.add(nei);
                    order.add(nei);
                }
            }
        }

        
        for(int i = 0; i < indegree.length; i++){
            if(indegree[i] > 0){
                return new int[0];
            }
        }
        return order.stream()
                           .mapToInt(Integer::intValue)
                           .toArray();


    }
}
