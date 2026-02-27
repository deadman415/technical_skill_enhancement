import java.util.*;

public class CriticalLinks {

    private int time = 0;

    public static void main(String[] args) {
        // sample graph as adjacency list
        int n = 5;
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        // edges: 0-1, 1-2, 2-0, 1-3, 3-4
        graph.get(0).add(1);
        graph.get(1).add(0);
        graph.get(1).add(2);
        graph.get(2).add(1);
        graph.get(2).add(0);
        graph.get(0).add(2);
        graph.get(1).add(3);
        graph.get(3).add(1);
        graph.get(3).add(4);
        graph.get(4).add(3);

        CriticalLinks cl = new CriticalLinks();
        List<List<Integer>> bridges = cl.findBridges(n, graph);
        System.out.println("Bridges in graph: " + bridges);
    }

    public List<List<Integer>> findBridges(int n, List<List<Integer>> graph) {

        int[] disc = new int[n];
        int[] low = new int[n];
        Arrays.fill(disc, -1);

        List<List<Integer>> bridges = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (disc[i] == -1) {
                dfs(i, -1, graph, disc, low, bridges);
            }
        }

        return bridges;
    }

    private void dfs(int u, int parent, List<List<Integer>> graph,
                     int[] disc, int[] low,
                     List<List<Integer>> bridges) {

        disc[u] = low[u] = time++;

        for (int v : graph.get(u)) {

            if (v == parent) continue;

            if (disc[v] == -1) {
                dfs(v, u, graph, disc, low, bridges);
                low[u] = Math.min(low[u], low[v]);

                if (low[v] > disc[u]) {
                    bridges.add(Arrays.asList(u, v));
                }
            } else {
                low[u] = Math.min(low[u], disc[v]);
            }
        }
    }
}