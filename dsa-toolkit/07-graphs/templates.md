# Graph Templates

## Graph Representation

### Adjacency List (Weighted)
```java
// For weighted graphs: int[][][] where graph[u] = {{v, weight}, {v2, weight2}, ...}
List<List<int[]>> buildAdjList(int[][] edges, int n) {
    List<List<int[]>> graph = new ArrayList<>();
    for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
    for (int[] edge : edges) {
        graph.get(edge[0]).add(new int[]{edge[1], edge[2]});
        graph.get(edge[1]).add(new int[]{edge[0], edge[2]}); // remove for directed
    }
    return graph;
}
```

### Adjacency List (Unweighted)
```java
List<List<Integer>> buildAdjList(int[][] edges, int n) {
    List<List<Integer>> graph = new ArrayList<>();
    for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
    for (int[] edge : edges) {
        graph.get(edge[0]).add(edge[1]);
        graph.get(edge[1]).add(edge[0]); // remove for directed
    }
    return graph;
}
```

## 1. DFS (Recursive)
Use when: Explore all paths, connected components, cycle detection
```java
void dfs(int node, List<List<Integer>> graph, boolean[] visited) {
    visited[node] = true;
    for (int neighbor : graph.get(node)) {
        if (!visited[neighbor]) {
            dfs(neighbor, graph, visited);
        }
    }
}
```

## 2. DFS (Iterative)
```java
void dfsIterative(int start, List<List<Integer>> graph, boolean[] visited) {
    Stack<Integer> stack = new Stack<>();
    stack.push(start);
    while (!stack.isEmpty()) {
        int node = stack.pop();
        if (visited[node]) continue;
        visited[node] = true;
        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) stack.push(neighbor);
        }
    }
}
```

## 3. BFS
Use when: Shortest path (unweighted), level-by-level, multi-source
```java
void bfs(int start, List<List<Integer>> graph, boolean[] visited) {
    Queue<Integer> queue = new LinkedList<>();
    queue.offer(start);
    visited[start] = true;
    while (!queue.isEmpty()) {
        int node = queue.poll();
        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                visited[neighbor] = true;
                queue.offer(neighbor);
            }
        }
    }
}
```

## 4. BFS - Shortest Path (Unweighted)
```java
int[] bfsShortestPath(int src, List<List<Integer>> graph, int n) {
    int[] dist = new int[n];
    Arrays.fill(dist, -1);
    dist[src] = 0;
    Queue<Integer> queue = new LinkedList<>();
    queue.offer(src);
    while (!queue.isEmpty()) {
        int node = queue.poll();
        for (int neighbor : graph.get(node)) {
            if (dist[neighbor] == -1) {
                dist[neighbor] = dist[node] + 1;
                queue.offer(neighbor);
            }
        }
    }
    return dist;
}
```

## 5. Dijkstra's Algorithm (Shortest Path - Non-negative weights)
Use when: Shortest path from source, no negative edges
```java
int[] dijkstra(List<List<int[]>> graph, int src, int n) {
    int[] dist = new int[n];
    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[src] = 0;
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
    pq.offer(new int[]{src, 0});
    while (!pq.isEmpty()) {
        int[] curr = pq.poll();
        int u = curr[0], d = curr[1];
        if (d > dist[u]) continue; // skip outdated entry
        for (int[] neighbor : graph.get(u)) {
            int v = neighbor[0], w = neighbor[1];
            if (dist[u] + w < dist[v]) {
                dist[v] = dist[u] + w;
                pq.offer(new int[]{v, dist[v]});
            }
        }
    }
    return dist;
}
```

## 6. Bellman-Ford Algorithm (Shortest Path - Handles negative weights)
Use when: Negative weights exist, detect negative cycles
```java
int[] bellmanFord(int[][] edges, int src, int n) {
    int[] dist = new int[n];
    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[src] = 0;
    for (int i = 0; i < n - 1; i++) {
        boolean updated = false;
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                dist[v] = dist[u] + w;
                updated = true;
            }
        }
        if (!updated) break; // early termination
    }
    // Check for negative cycle
    for (int[] edge : edges) {
        int u = edge[0], v = edge[1], w = edge[2];
        if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
            // Negative cycle detected
            return null;
        }
    }
    return dist;
}
```

## 7. Floyd-Warshall Algorithm (All-Pairs Shortest Path)
Use when: Shortest path between ALL pairs of vertices
```java
int[][] floydWarshall(int[][] dist, int n) {
    // dist[i][j] = weight from i to j, or INF if no edge, 0 if i==j
    for (int k = 0; k < n; k++) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (dist[i][k] != Integer.MAX_VALUE && dist[k][j] != Integer.MAX_VALUE) {
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                }
            }
        }
    }
    return dist;
}
```

## 8. Prim's Algorithm (Minimum Spanning Tree)
Use when: Find MST, minimum cost to connect all nodes
```java
int primMST(List<List<int[]>> graph, int n) {
    boolean[] inMST = new boolean[n];
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
    pq.offer(new int[]{0, 0}); // {node, weight}
    int totalCost = 0;
    while (!pq.isEmpty()) {
        int[] curr = pq.poll();
        int u = curr[0], w = curr[1];
        if (inMST[u]) continue;
        inMST[u] = true;
        totalCost += w;
        for (int[] neighbor : graph.get(u)) {
            if (!inMST[neighbor[0]]) {
                pq.offer(new int[]{neighbor[0], neighbor[1]});
            }
        }
    }
    return totalCost;
}
```

## 9. Kruskal's Algorithm (Minimum Spanning Tree)
Use when: Find MST using edge list, Union-Find based
```java
int kruskalMST(int[][] edges, int n) {
    Arrays.sort(edges, (a, b) -> a[2] - b[2]); // sort by weight
    UnionFind uf = new UnionFind(n);
    int totalCost = 0;
    int edgesUsed = 0;
    for (int[] edge : edges) {
        if (uf.union(edge[0], edge[1])) {
            totalCost += edge[2];
            edgesUsed++;
            if (edgesUsed == n - 1) break;
        }
    }
    return totalCost;
}
```

## 10. Union-Find (Disjoint Set Union)
Use when: Connected components, cycle detection, Kruskal's MST
```java
class UnionFind {
    int[] parent, rank;

    UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
    }

    int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]); // path compression
        return parent[x];
    }

    boolean union(int x, int y) {
        int px = find(x), py = find(y);
        if (px == py) return false; // already connected
        if (rank[px] < rank[py]) { int temp = px; px = py; py = temp; }
        parent[py] = px;
        if (rank[px] == rank[py]) rank[px]++;
        return true;
    }
}
```

## 11. Topological Sort (Kahn's Algorithm - BFS)
Use when: Ordering with dependencies, course scheduling
```java
int[] topologicalSort(List<List<Integer>> graph, int[] inDegree, int n) {
    Queue<Integer> queue = new LinkedList<>();
    for (int i = 0; i < n; i++) {
        if (inDegree[i] == 0) queue.offer(i);
    }
    int[] order = new int[n];
    int idx = 0;
    while (!queue.isEmpty()) {
        int node = queue.poll();
        order[idx++] = node;
        for (int neighbor : graph.get(node)) {
            inDegree[neighbor]--;
            if (inDegree[neighbor] == 0) queue.offer(neighbor);
        }
    }
    return idx == n ? order : null; // null = cycle exists
}
```

## 12. Topological Sort (DFS)
```java
int[] topoOrder;
int topoIdx;

void topoDFS(int node, List<List<Integer>> graph, boolean[] visited) {
    visited[node] = true;
    for (int neighbor : graph.get(node)) {
        if (!visited[neighbor]) topoDFS(neighbor, graph, visited);
    }
    topoOrder[topoIdx--] = node; // add to result in reverse
}

int[] topologicalSortDFS(List<List<Integer>> graph, int n) {
    boolean[] visited = new boolean[n];
    topoOrder = new int[n];
    topoIdx = n - 1;
    for (int i = 0; i < n; i++) {
        if (!visited[i]) topoDFS(i, graph, visited);
    }
    return topoOrder;
}
```

## 13. Cycle Detection (Directed Graph - DFS)
```java
boolean hasCycleDirected(List<List<Integer>> graph, int n) {
    int[] state = new int[n]; // 0=unvisited, 1=visiting, 2=visited
    for (int i = 0; i < n; i++) {
        if (state[i] == 0 && dfsCycle(i, graph, state)) return true;
    }
    return false;
}

boolean dfsCycle(int node, List<List<Integer>> graph, int[] state) {
    state[node] = 1; // visiting
    for (int neighbor : graph.get(node)) {
        if (state[neighbor] == 1) return true;
        if (state[neighbor] == 0 && dfsCycle(neighbor, graph, state)) return true;
    }
    state[node] = 2; // visited
    return false;
}
```

## 14. Cycle Detection (Undirected Graph - BFS/DFS)
```java
boolean hasCycleUndirected(List<List<Integer>> graph, int n) {
    boolean[] visited = new boolean[n];
    for (int i = 0; i < n; i++) {
        if (!visited[i] && bfsCycle(i, graph, visited)) return true;
    }
    return false;
}

boolean bfsCycle(int start, List<List<Integer>> graph, boolean[] visited) {
    Queue<int[]> queue = new LinkedList<>(); // {node, parent}
    queue.offer(new int[]{start, -1});
    visited[start] = true;
    while (!queue.isEmpty()) {
        int[] curr = queue.poll();
        int node = curr[0], parent = curr[1];
        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                visited[neighbor] = true;
                queue.offer(new int[]{neighbor, node});
            } else if (neighbor != parent) return true;
        }
    }
    return false;
}
```

## 15. Number of Islands (Grid DFS/BFS)
Use when: Count connected components in grid
```java
int numIslands(char[][] grid) {
    int count = 0;
    for (int i = 0; i < grid.length; i++) {
        for (int j = 0; j < grid[0].length; j++) {
            if (grid[i][j] == '1') {
                dfsIsland(grid, i, j);
                count++;
            }
        }
    }
    return count;
}

void dfsIsland(char[][] grid, int i, int j) {
    if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] != '1') return;
    grid[i][j] = '0'; // mark visited
    dfsIsland(grid, i + 1, j);
    dfsIsland(grid, i - 1, j);
    dfsIsland(grid, i, j + 1);
    dfsIsland(grid, i, j - 1);
}
```

## 16. BFS - Multi-Source
Use when: Start from multiple sources simultaneously (Rotting Oranges)
```java
int multiSourceBFS(int[][] grid) {
    Queue<int[]> queue = new LinkedList<>();
    int fresh = 0;
    for (int i = 0; i < grid.length; i++) {
        for (int j = 0; j < grid[0].length; j++) {
            if (grid[i][j] == 2) queue.offer(new int[]{i, j});
            else if (grid[i][j] == 1) fresh++;
        }
    }
    if (fresh == 0) return 0;
    int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};
    int minutes = 0;
    while (!queue.isEmpty()) {
        int size = queue.size();
        minutes++;
        for (int i = 0; i < size; i++) {
            int[] curr = queue.poll();
            for (int[] d : dirs) {
                int ni = curr[0] + d[0], nj = curr[1] + d[1];
                if (ni >= 0 && ni < grid.length && nj >= 0 && nj < grid[0].length && grid[ni][nj] == 1) {
                    grid[ni][nj] = 2;
                    fresh--;
                    queue.offer(new int[]{ni, nj});
                }
            }
        }
    }
    return fresh == 0 ? minutes - 1 : -1;
}
```