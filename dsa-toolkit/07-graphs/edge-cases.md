# Graph Edge Cases Checklist

## Input
- [ ] Empty graph (0 nodes)
- [ ] Single node (no edges)
- [ ] Two nodes, one edge
- [ ] Disconnected components
- [ ] Very large graph (10^4+ nodes)

## Edges
- [ ] Self-loop (node connected to itself)
- [ ] Multiple edges between same nodes
- [ ] No edges at all
- [ ] Complete graph (every node connected to every other)

## Directed vs Undirected
- [ ] Make sure you're building the correct adjacency list
- [ ] For directed: only add one direction
- [ ] For undirected: add both directions

## Dijkstra Specific
- [ ] Source equals destination
- [ ] Unreachable destination (return -1 or MAX_VALUE)
- [ ] Negative weights → use Bellman-Ford instead!
- [ ] Multiple paths to same node

## Bellman-Ford Specific
- [ ] Negative cycle detection
- [ ] Source can reach all nodes
- [ ] `dist[u] != MAX_VALUE` before adding (overflow check!)

## Floyd-Warshall Specific
- [ ] `dist[i][i] = 0` for all i
- [ ] Overflow: check `dist[i][k] != MAX_VALUE` before adding
- [ ] Negative cycle: check `dist[i][i] < 0`

## MST Specific
- [ ] Graph must be connected for spanning tree to exist
- [ ] Check if all nodes are covered
- [ ] Multiple MSTs possible (same weight)

## Topological Sort Specific
- [ ] Cycle exists → no valid ordering → return empty/null
- [ ] Multiple valid orderings possible
- [ ] Disconnected graph

## Union-Find Specific
- [ ] Already connected nodes (union returns false)
- [ ] Path compression applied?
- [ ] Union by rank to keep tree flat

## Grid Problems
- [ ] Empty grid
- [ ] Single cell
- [ ] All cells same value
- [ ] Boundary cells (don't go out of bounds)
- [ ] `i-1 >= 0`, `j-1 >= 0` checks

## General
- [ ] 0-indexed vs 1-indexed nodes
- [ ] Memory: adjacency list vs adjacency matrix
- [ ] Time complexity: O(V+E) for BFS/DFS, O(E log V) for Dijkstra