class Solution {
    Set<Integer> cycle = new HashSet<>();
    int cycleStart = -1;

    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;

        List<List<Integer>> graph = new ArrayList<>();
        boolean[] visited = new boolean[n + 1];

        for(int i = 0; i <= n; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        hasCycle(graph, 1, -1, visited);

        for(int i = edges.length - 1; i >= 0; i--){
            int u = edges[i][0];
            int v = edges[i][1];

            if(cycle.contains(u) && cycle.contains(v)){
                return new int[]{u,v};
            }
        }

        return new int[0];
    }

    public boolean hasCycle(List<List<Integer>> graph, int node, int parent, boolean[] visited){
        if(visited[node] == true){
            cycleStart = node;
            return true;
        }

        visited[node] = true;

        for(int nei : graph.get(node)){
            if(nei == parent){
                continue;
            }
            if(hasCycle(graph, nei, node, visited) == true){
                if(cycleStart != -1){
                    cycle.add(node);
                }
                if(cycleStart == node){
                    cycleStart = -1;
                }
                return true;
            }
        }

        return false;
    }
}
