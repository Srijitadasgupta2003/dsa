package graphs;

import java.util.*;

public class PrimsMST {

    static class Edge {
        int to;
        int weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static class MSTResult {
        int totalWeight;
        List<int[]> edges;

        MSTResult(int totalWeight, List<int[]> edges) {
            this.totalWeight = totalWeight;
            this.edges = edges;
        }
    }

    public static MSTResult primMST(List<List<Edge>> graph) {
        int n = graph.size();
        boolean[] inMST = new boolean[n];
        int totalWeight = 0;
        List<int[]> mstEdges = new ArrayList<>();

        // {weight, node, parent}
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, 0, -1});

        while (!pq.isEmpty() && mstEdges.size() < n - 1) {
            int[] curr = pq.poll();
            int w = curr[0], u = curr[1], parent = curr[2];

            if (inMST[u]) continue;
            inMST[u] = true;
            totalWeight += w;

            if (parent != -1) {
                mstEdges.add(new int[]{parent, u, w});
            }

            for (Edge edge : graph.get(u)) {
                if (!inMST[edge.to]) {
                    pq.offer(new int[]{edge.weight, edge.to, u});
                }
            }
        }

        return new MSTResult(totalWeight, mstEdges);
    }

    public static void main(String[] args) {
        // Graph: 5 nodes
        // 0-1:2, 0-3:6, 1-2:3, 1-3:8, 1-4:5, 2-4:7, 3-4:9
        int n = 5;
        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());

        addUndirected(graph, 0, 1, 2);
        addUndirected(graph, 0, 3, 6);
        addUndirected(graph, 1, 2, 3);
        addUndirected(graph, 1, 3, 8);
        addUndirected(graph, 1, 4, 5);
        addUndirected(graph, 2, 4, 7);
        addUndirected(graph, 3, 4, 9);

        MSTResult result = primMST(graph);
        System.out.println("MST total weight: " + result.totalWeight + " (expected 16)");
        System.out.println("MST edges:");
        for (int[] edge : result.edges) {
            System.out.println("  " + edge[0] + " - " + edge[1] + " : " + edge[2]);
        }

        // Test 2: Simple triangle
        List<List<Edge>> g2 = new ArrayList<>();
        for (int i = 0; i < 3; i++) g2.add(new ArrayList<>());
        addUndirected(g2, 0, 1, 1);
        addUndirected(g2, 1, 2, 2);
        addUndirected(g2, 0, 2, 3);

        MSTResult result2 = primMST(g2);
        System.out.println("Triangle MST weight: " + result2.totalWeight + " (expected 3)");
    }

    private static void addUndirected(List<List<Edge>> g, int u, int v, int w) {
        g.get(u).add(new Edge(v, w));
        g.get(v).add(new Edge(u, w));
    }
}
