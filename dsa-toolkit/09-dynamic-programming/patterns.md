# DP Patterns

## Pattern 1: "Count ways / number of paths"
**Logic**: `dp[i] = dp[i-1] + dp[i-2] + ...` (sum of ways to reach previous states)
**Code**: Climbing Stairs, Unique Paths
**Blanks**: The recurrence sum
**Key**: Base case is usually 1

## Pattern 2: "Min/Max cost to reach state"
**Logic**: `dp[i] = min/max(dp[i-1], dp[i-2], ...) + cost[i]`
**Code**: Min Cost Climbing Stairs, Coin Change
**Blanks**: The min/max operation
**Key**: Base case is usually 0 or cost[0]

## Pattern 3: "True/False decision"
**Logic**: `dp[i] = dp[i-1] || dp[i-2] || ...`
**Code**: Partition Equal Subset Sum, Word Break
**Blanks**: The OR condition
**Key**: Base case is usually true

## Pattern 4: "Choose or not choose (0/1)"
**Logic**: `dp[i] = max(dp[i-1], dp[i-2] + value[i])`
**Code**: House Robber, 0/1 Knapsack
**Blanks**: None
**Key**: Iterate backwards for space optimization

## Pattern 5: "Two sequences (LCS, Edit Distance)"
**Logic**: `dp[i][j]` = answer for first i chars of string1, first j chars of string2
**Code**: Templates #6, #8
**Blanks**: Match vs mismatch cases
**Key**: If chars match: `dp[i-1][j-1] + 1`. Else: min/max of three neighbors

## Pattern 6: "Interval DP (MCM)"
**Logic**: `dp[i][j]` = answer for range [i, j]. Try all partition points k.
**Code**: Template #9
**Blanks**: The partition cost calculation
**Key**: Iterate by length (2 to n), not by index

## Pattern 7: "Longest increasing/growing subsequence"
**Logic**: `dp[i]` = best answer ending at i. Check all j < i.
**Code**: Template #7
**Blanks**: The comparison condition
**Key**: O(n log n) with binary search

## Pattern 8: "Knapsack variants"
**Logic**: For each item, decide: include it or not
**Code**: Templates #4, #5
**Blanks**: None
**Key**: 0/1 → iterate backwards. Unbounded → iterate forwards

## How to Identify DP
1. Problem asks for count, min/max, true/false
2. Problem has overlapping subproblems
3. Problem has optimal substructure
4. Can be broken into smaller subproblems
