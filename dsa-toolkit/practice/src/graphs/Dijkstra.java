package graphs;

import java.util.*;

public class Dijkstra {

    static class Edge {
        int to;
        int weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    public static int[] dijkstra(List<List<Edge>> graph, int source) {
        int n = graph.size();
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        // {distance, node}
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, source});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int d = curr[0];
            int u = curr[1];

            if (d > dist[u]) continue;

            for (Edge edge : graph.get(u)) {
                int v = edge.to;
                int w = edge.weight;
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[]{dist[v], v});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        // Graph with 5 nodes (0-4)
        // 0 --4--> 1 --1--> 2
        // 0 --2--> 2
        // 1 --3--> 3
        // 2 --1--> 1 --5--> 3
        // 2 --3--> 3 --2--> 4
        int n = 5;
        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());

        graph.get(0).add(new Edge(1, 4));
        graph.get(0).add(new Edge(2, 2));
        graph.get(1).add(new Edge(2, 1));
        graph.get(1).add(new Edge(3, 5));
        graph.get(2).add(new Edge(1, 1));
        graph.get(2).add(new Edge(3, 3));
        graph.get(3).add(new Edge(4, 2));

        // Test 1: Shortest distances from node 0
        int[] dist = dijkstra(graph, 0);
        System.out.println("From node 0: " + Arrays.toString(dist));
        System.out.println("  (expected [0, 3, 2, 5, 7])");

        // Test 2: Shortest distances from node 2
        int[] dist2 = dijkstra(graph, 2);
        System.out.println("From node 2: " + Arrays.toString(dist2));
        System.out.println("  (expected [2147483647, 1, 0, 3, 5])");
    }
}
