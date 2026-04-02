# Backtracking Patterns

## Pattern 1: "Generate all subsets"
**Logic**: For each element: include it or not
**Code**: Templates #1, #2
**Blanks**: None
**Key**: `start` parameter prevents duplicates. `result.add(new ArrayList<>(current))` copies

## Pattern 2: "Generate all permutations"
**Logic**: For each position: try all unused elements
**Code**: Template #3
**Blanks**: None
**Key**: `used[]` array tracks what's in current permutation

## Pattern 3: "Find combinations summing to target"
**Logic**: Try each candidate, subtract from target
**Code**: Templates #4, #5
**Blanks**: None
**Key**: Sort first for pruning (`if (candidates[i] > remain) break`)

## Pattern 4: "Place items on grid (N-Queens, Sudoku)"
**Logic**: Try placing at each position, check constraints
**Code**: Template #6
**Blanks**: None
**Key**: Use separate arrays for constraint tracking (cols, diagonals)

## Pattern 5: "Search for word/path in grid"
**Logic**: DFS from each cell, mark visited, restore on backtrack
**Code**: Template #7
**Blanks**: None
**Key**: `board[i][j] = '#'` to mark, restore after recursion

## Pattern 6: "Generate valid parentheses/strings"
**Logic**: Track counts, add only valid characters
**Code**: Template #8
**Blanks**: None
**Key**: `close < open` ensures validity

## Pattern 7: "Partition string into valid parts"
**Logic**: Try all cut positions, check validity
**Code**: Template #9
**Blanks**: None
**Key**: `end` in loop goes up to `s.length()`

## Common Mistakes
1. **Not copying the list**: `result.add(new ArrayList<>(current))` NOT `result.add(current)`
2. **Not restoring state**: Always undo choices after recursive call
3. **Duplicate handling**: Sort + skip `if (i > start && nums[i] == nums[i-1])`
4. **Forgetting `start` parameter**: Without it, you get duplicates
