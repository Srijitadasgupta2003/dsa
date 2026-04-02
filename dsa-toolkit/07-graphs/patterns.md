# Graph Patterns

## Pattern 1: "Shortest path (unweighted)"
**Logic**: BFS from source
**Code**: Template #4 (BFS Shortest Path)
**Blanks**: None
**Key**: BFS guarantees shortest path in unweighted graphs

## Pattern 2: "Shortest path (weighted, no negative)"
**Logic**: Dijkstra's algorithm with min-heap
**Code**: Template #5
**Blanks**: None
**Key**: `if (d > dist[u]) continue;` skips outdated entries
**LeetCode**: Network Delay Time (743)

## Pattern 3: "Shortest path (weighted, may have negative)"
**Logic**: Bellman-Ford - relax edges n-1 times
**Code**: Template #6
**Blanks**: None
**Key**: Run n-1 iterations, then check for negative cycle
**LeetCode**: Cheapest Flights Within K Stops (787)

## Pattern 4: "All-pairs shortest path"
**Logic**: Floyd-Warshall - try all intermediate vertices
**Code**: Template #7
**Blanks**: None
**Key**: `dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j])`
**LeetCode**: Find the City (1334)

## Pattern 5: "Minimum spanning tree / min cost to connect"
**Logic**: Prim's (grow from node) or Kruskal's (sort edges + Union-Find)
**Code**: Templates #8, #9
**Blanks**: None
**Key**: MST has exactly n-1 edges
**LeetCode**: Min Cost to Connect All Points (1584)

## Pattern 6: "Topological ordering / course scheduling"
**Logic**: Kahn's BFS or DFS post-order
**Code**: Templates #11, #12
**Blanks**: None
**Key**: If `idx != n`, cycle exists → impossible ordering
**LeetCode**: Course Schedule (207), Course Schedule II (210)

## Pattern 7: "Connected components / redundant connection"
**Logic**: Union-Find
**Code**: Template #10
**Blanks**: None
**Key**: If `find(x) == find(y)` → already connected
**LeetCode**: Redundant Connection (684)

## Pattern 8: "Count islands / flood fill"
**Logic**: DFS/BFS on grid, mark visited
**Code**: Template #15
**Blanks**: None
**Key**: Modify grid in-place to mark visited, OR use separate visited array
**LeetCode**: Number of Islands (200)

## Pattern 9: "Multi-source spread (rotting oranges)"
**Logic**: BFS from all sources simultaneously
**Code**: Template #16
**Blanks**: None
**Key**: Add all sources to queue first, then BFS
**LeetCode**: Rotting Oranges (994)

## Pattern 10: "Cycle detection"
**Logic**: DFS with state array (directed) or parent tracking (undirected)
**Code**: Templates #13, #14
**Blanks**: None
**Key**: Directed: 3 states (unvisited/visiting/visited). Undirected: check parent

## When to Use Which Algorithm

| Problem | Unweighted | Weighted (no neg) | Weighted (neg) |
|---------|-----------|-------------------|----------------|
| Single source shortest | BFS | Dijkstra | Bellman-Ford |
| All pairs shortest | BFS × n | Dijkstra × n | Floyd-Warshall |
| Min spanning tree | N/A | Prim's / Kruskal's | N/A |
| Ordering | Topo Sort | Topo Sort | Topo Sort |