package graphs;

import java.util.Arrays;

public class BellmanFord {

    static class Edge {
        int from, to, weight;

        Edge(int from, int to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
    }

    public static int[] bellmanFord(int n, Edge[] edges, int source) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean updated = false;
            for (Edge edge : edges) {
                if (dist[edge.from] != Integer.MAX_VALUE
                        && dist[edge.from] + edge.weight < dist[edge.to]) {
                    dist[edge.to] = dist[edge.from] + edge.weight;
                    updated = true;
                }
            }
            if (!updated) break;
        }

        // Check for negative cycles
        for (Edge edge : edges) {
            if (dist[edge.from] != Integer.MAX_VALUE
                    && dist[edge.from] + edge.weight < dist[edge.to]) {
                System.out.println("Negative cycle detected!");
                return null;
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        // Test 1: Standard graph with negative edge (no negative cycle)
        int n1 = 5;
        Edge[] edges1 = {
            new Edge(0, 1, 6),
            new Edge(0, 3, 7),
            new Edge(1, 2, 5),
            new Edge(1, 3, 8),
            new Edge(1, 4, -4),
            new Edge(2, 1, -2),
            new Edge(3, 2, -3),
            new Edge(3, 4, 9),
            new Edge(4, 0, 2),
            new Edge(4, 2, 7)
        };
        int[] dist1 = bellmanFord(n1, edges1, 0);
        System.out.println("Test 1: " + Arrays.toString(dist1));
        System.out.println("  (expected [0, 2, 4, 7, -2])");

        // Test 2: Graph with negative cycle
        int n2 = 3;
        Edge[] edges2 = {
            new Edge(0, 1, 1),
            new Edge(1, 2, -3),
            new Edge(2, 0, 1)
        };
        int[] dist2 = bellmanFord(n2, edges2, 0);
        System.out.println("Test 2: " + (dist2 == null ? "null (negative cycle)" : Arrays.toString(dist2)));
        System.out.println("  (expected null - negative cycle)");

        // Test 3: Single node
        int[] dist3 = bellmanFord(1, new Edge[0], 0);
        System.out.println("Test 3: " + Arrays.toString(dist3) + " (expected [0])");
    }
}
