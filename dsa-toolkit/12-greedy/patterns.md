# Greedy Patterns

## Pattern 1: "Select maximum non-overlapping intervals"
**Logic**: Sort by end time, greedily pick earliest ending
**Code**: Template #1
**Blanks**: None
**Key**: Sort by END time, not start time

## Pattern 2: "Can we reach / min steps to reach"
**Logic**: Track farthest reachable, update as we go
**Code**: Templates #2, #3
**Blanks**: None
**Key**: `if (i > maxReach) return false;`

## Pattern 3: "Maximize profit with constraints"
**Logic**: Sort by profit, assign to latest available slot
**Code**: Template #6 (Job Sequencing)
**Blanks**: None
**Key**: Sort by profit descending, find latest slot ≤ deadline

## Pattern 4: "Optimal encoding / merge with min cost"
**Logic**: Always merge two smallest (min heap)
**Code**: Template #7 (Huffman)
**Blanks**: None
**Key**: Priority queue with smallest first

## Pattern 5: "Partition into groups"
**Logic**: Track boundaries, cut when possible
**Code**: Template #5
**Blanks**: None
**Key**: `end = Math.max(end, lastIndex[char])`

## Greedy vs DP
- **Greedy**: Make locally optimal choice, never reconsider
- **DP**: Consider all choices, store results for overlapping subproblems
- **Greedy works when**: Local optimum = global optimum (interval scheduling, Huffman)
- **DP needed when**: Choices depend on future (knapsack, LCS)
