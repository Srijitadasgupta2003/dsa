package graphs;

import java.util.*;

public class TopologicalSort {

    public static List<Integer> topologicalSort(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] inDegree = new int[n];

        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());

        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            inDegree[edge[1]]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) queue.offer(i);
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int neighbor : graph.get(node)) {
                inDegree[neighbor]--;
                if (inDegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        if (order.size() != n) {
            System.out.println("Cycle detected! Topological sort not possible.");
            return Collections.emptyList();
        }
        return order;
    }

    public static void main(String[] args) {
        // Test 1: Course prerequisites
        // 0: CS101, 1: CS201, 2: CS301, 3: MATH101, 4: MATH201
        // Prerequisites: CS101->CS201, CS201->CS301, MATH101->MATH201, CS101->MATH201
        int[][] edges1 = {
            {0, 1}, {1, 2}, {3, 4}, {0, 4}
        };
        List<Integer> result1 = topologicalSort(5, edges1);
        System.out.println("Test 1: " + result1);
        System.out.println("  (valid order - 0 before 1, 1 before 2, 3 before 4, 0 before 4)");

        // Test 2: Simple chain 0->1->2->3
        int[][] edges2 = {{0, 1}, {1, 2}, {2, 3}};
        List<Integer> result2 = topologicalSort(4, edges2);
        System.out.println("Test 2: " + result2 + " (expected [0, 1, 2, 3])");

        // Test 3: Cycle detection
        int[][] edges3 = {{0, 1}, {1, 2}, {2, 0}};
        List<Integer> result3 = topologicalSort(3, edges3);
        System.out.println("Test 3: " + result3 + " (expected [] - cycle)");

        // Test 4: Diamond shape
        int[][] edges4 = {{0, 1}, {0, 2}, {1, 3}, {2, 3}};
        List<Integer> result4 = topologicalSort(4, edges4);
        System.out.println("Test 4: " + result4 + " (0 before 1,2; 1,2 before 3)");
    }
}
