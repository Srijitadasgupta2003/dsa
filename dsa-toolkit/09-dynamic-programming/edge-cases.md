# DP Edge Cases Checklist

## Base Cases
- [ ] Empty input (n = 0)
- [ ] Single element (n = 1)
- [ ] Two elements (n = 2)
- [ ] Target = 0
- [ ] Target = 1

## State Definition
- [ ] Clearly define what dp[i] means
- [ ] Index: 0-based or 1-based?
- [ ] Does dp[i] represent "ending at i" or "up to i"?

## Recurrence
- [ ] All transitions covered?
- [ ] No infinite loop in recurrence?
- [ ] Correct min/max operation?

## Knapsack Specific
- [ ] Capacity = 0 → answer is 0
- [ ] Item weight > capacity → skip
- [ ] 0/1: iterate capacity backwards
- [ ] Unbounded: iterate capacity forwards

## String DP
- [ ] Empty strings
- [ ] One empty, one non-empty
- [ ] Identical strings
- [ ] Completely different strings
- [ ] Single character strings

## Integer Overflow
- [ ] Use `long` if sum can exceed 2^31
- [ ] `Integer.MAX_VALUE` for initialization, not `0`

## Common Mistakes
- [ ] Wrong base case values
- [ ] Off-by-one in indices
- [ ] Not handling duplicates (in subset problems)
- [ ] Confusing "ending at" vs "up to"
