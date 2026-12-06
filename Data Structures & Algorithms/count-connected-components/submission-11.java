class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();

        boolean[] visited = new boolean[n];

        for(int i = 0; i < n; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        int count = 0;
        for(int i = 0; i < n; i++){
            if(visited[i] == false){
                count++;
                dfs(graph, visited, i, -1);
            }
        }
        

        return count;
    }

    public void dfs(List<List<Integer>> graph, boolean[] visited, int node, int parent){
        if(visited[node] == true){
            return;
        }


        visited[node] = true;

        for(int nei : graph.get(node)){
            if(nei == parent){
                continue;
            }

            dfs(graph, visited, nei, node);
        }

    }
}
