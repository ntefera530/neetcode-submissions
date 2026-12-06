class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        int[] indegree = new int[numCourses];

        Queue<Integer> q = new LinkedList<>();

        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < numCourses; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] pre : prerequisites){
            indegree[pre[0]]++;
            graph.get(pre[1]).add(pre[0]);
        }  

        for(int i = 0; i < indegree.length; i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        } 

        while(!q.isEmpty()){
            int node = q.poll();

            for(int nei : graph.get(node)){
                indegree[nei]--;
                if(indegree[nei] == 0){
                    q.add(nei);
                }
            }
        }

        for(int i = 0; i < indegree.length; i++){
            if(indegree[i] > 0){
                return false;
            }
        } 
        return true;    
    }
}
