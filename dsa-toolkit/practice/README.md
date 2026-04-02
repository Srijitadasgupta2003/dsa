# DSA Practice

Ready-to-run Java solutions for common interview problems. Each file is compilable and includes test cases.

## Structure

```
practice/src/
├── arrays/           # TwoSum, ThreeSum, BinarySearch
├── trees/            # BinaryTreeInorder
├── graphs/           # Dijkstra, BellmanFord, PrimsMST, TopologicalSort
├── dp/               # Knapsack, CoinChange
├── backtracking/     # Permutations
├── linkedlists/      # ReverseLinkedList
├── stacks/           # ValidParentheses
└── greedy/           # JobSequencing
```

## Compile & Run

```bash
# Compile a single file
javac -d out src/arrays/TwoSum.java

# Run it
java -cp out arrays.TwoSum

# Compile everything
javac -d out -sourcepath src src/**/*.java

# Run all tests (PowerShell)
Get-ChildItem -Recurse -Filter *.java src | ForEach-Object {
    $class = ($_.FullName -replace '.*src\\', '' -replace '\\', '.' -replace '.java', '')
    Write-Host "`n=== $class ===" -ForegroundColor Cyan
    java -cp out $class
}
```

## Problem → Solution Reference

| Problem | File | Technique |
|---|---|---|
| Two Sum | `arrays/TwoSum.java` | HashMap |
| Three Sum | `arrays/ThreeSum.java` | Sort + Two Pointers |
| Binary Search | `arrays/BinarySearch.java` | Binary Search, Lower/Upper Bound |
| Inorder Traversal | `trees/BinaryTreeInorder.java` | Recursive + Iterative (Stack) |
| Shortest Path | `graphs/Dijkstra.java` | Dijkstra + PriorityQueue |
| Shortest Path (negative) | `graphs/BellmanFord.java` | Bellman-Ford + neg cycle detection |
| Minimum Spanning Tree | `graphs/PrimsMST.java` | Prim's + PriorityQueue |
| Topological Sort | `graphs/TopologicalSort.java` | Kahn's (BFS + inDegree) |
| 0/1 Knapsack | `dp/Knapsack.java` | DP with space optimization |
| Coin Change | `dp/CoinChange.java` | Unbounded knapsack DP |
| Permutations | `backtracking/Permutations.java` | Backtracking (used array + swap) |
| Reverse Linked List | `linkedlists/ReverseLinkedList.java` | Iterative + Recursive |
| Valid Parentheses | `stacks/ValidParentheses.java` | Stack |
| Job Sequencing | `greedy/JobSequencing.java` | Greedy + deadline slots |

## Adding New Problems

1. Pick the matching package (or create a new one)
2. Add `package <name>;` at the top
3. Implement the solution in a `public static` method
4. Add test cases in `main()` with expected output in comments
