# Backtracking Edge Cases Checklist

## Input
- [ ] Empty array/string
- [ ] Single element
- [ ] All same elements (duplicates!)
- [ ] Already sorted (for subset/permutation)

## Subsets/Permutations
- [ ] Empty subset `[]` should be included in subsets
- [ ] Duplicate elements → skip at same level
- [ ] `result.add(new ArrayList<>(current))` - MUST copy!

## Combination Sum
- [ ] Target = 0 → return `[[]]`
- [ ] No combination possible → return `[]`
- [ ] Single candidate equals target
- [ ] All candidates > target

## N-Queens
- [ ] n = 1 → `[["Q"]]`
- [ ] n = 2 or n = 3 → no solution

## Word Search
- [ ] Word longer than grid cells
- [ ] Word is single character
- [ ] All cells same letter
- [ ] Word not in grid

## Parentheses
- [ ] n = 1 → `["()"]`
- [ ] n = 0 → `[""]`

## General
- [ ] Time complexity: often O(2^n) or O(n!) - verify it's acceptable
- [ ] Don't forget to restore state after recursion
- [ ] Always sort input if handling duplicates
