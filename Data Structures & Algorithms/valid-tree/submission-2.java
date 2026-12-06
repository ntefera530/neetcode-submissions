class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] visited = new int[n];

        for(int i = 0; i < n; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        boolean out = dfs(graph, visited, 0, -1);
        for(int i = 0; i < visited.length; i++){
            if(visited[i] == 0){
                return false;
            }
        }

        return out;
    }

    public boolean dfs(List<List<Integer>> graph, int[] visited, int node, int parent){
        if(visited[node] == 1){
            return false;
        }

        visited[node] = 1;
        for(int nei : graph.get(node)){
            if(nei == parent){
                continue;
            }
            if(dfs(graph,visited, nei, node) == false){
                return false;
            }

        }
        visited[node] = 2;

        return true;
    }
}
