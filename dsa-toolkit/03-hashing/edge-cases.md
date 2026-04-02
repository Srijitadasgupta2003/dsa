# Hashing Edge Case Checklist

## Before Writing Any Hashing Solution, Check These

### Empty / Null Input
- [ ] Empty array `[]`
- [ ] Empty string `""`
- [ ] Empty map/set operations
- [ ] Single element array `[1]`
- [ ] Single character string `"a"`

### Duplicate Handling
- [ ] All elements are the same `[1, 1, 1, 1]`
- [ ] All elements are unique `[1, 2, 3, 4]`
- [ ] No duplicates (should return false/empty for "find duplicate" problems)
- [ ] Exactly one duplicate among unique elements

### Value Ranges
- [ ] Negative numbers in input `[-1, -2, 3]`
- [ ] Zero as a valid value `[0, 0, 0]`
- [ ] Very large numbers (close to `Integer.MAX_VALUE` or `Integer.MIN_VALUE`)
- [ ] Overflow risk when summing (prefix sum problems)
- [ ] Mixed positive and negative that sum to zero

### Hash Collisions
- [ ] Different keys producing same hash (rare with Java's HashMap but conceptual)
- [ ] Custom hashCode implementation (if overriding equals, must override hashCode)
- [ ] Array-based hashing with modulo — choose prime modulus

### Size and Capacity
- [ ] Very large input (10^5+ elements) — HashMap is O(1) amortized
- [ ] Memory usage of HashMap vs array-based approach
- [ ] Initial capacity for HashMap to avoid rehashing

### Prefix Sum + HashMap
- [ ] prefixSum == target in the first element (sum from index 0)
- [ ] prefixSum - target == 0 (subarray from start)
- [ ] Initialize map with `{0: 1}` (or `{0: -1}` for index tracking)
- [ ] Modulo arithmetic edge: negative mod in Java gives negative result

### Frequency Map
- [ ] Character not in map — use `getOrDefault`
- [ ] Frequency becomes 0 — should you remove key or leave it?
- [ ] Comparing two frequency maps — use `.equals()` for value comparison
- [ ] Array-based frequency for constrained character sets (a-z)

### Two Sum Variants
- [ ] Same element used twice — usually not allowed
- [ ] Multiple valid pairs — return first, all, or any?
- [ ] No valid pair exists — what to return?
- [ ] Target is 0 with zeros in input `[0, 1, 0]`, target=0

### Group By / Bucket
- [ ] Empty groups (should they be included in result?)
- [ ] All items in same group
- [ ] Each item in its own group
- [ ] Key computation (sorting, counting) produces correct grouping

### Set Operations
- [ ] Adding duplicate returns `false` — use this for early termination
- [ ] Set iteration order is undefined (HashSet)
- [ ] Null elements — HashSet allows one null, TreeSet does not

### Common Pitfalls

| Pitfall | Example | Fix |
|---|---|---|
| Not initializing prefix sum map with 0 | Subarray from index 0 missed | `map.put(0, 1)` or `map.put(0, -1)` |
| Using `==` for Integer comparison | Auto-unboxing fails with large values | Use `.equals()` or `.intValue()` |
| Forgetting `getOrDefault` | NullPointer on missing key | Use `getOrDefault(key, 0)` |
| Modulo of negative number | `-1 % 5` in Java is `-1`, not `4` | Use `((sum % k) + k) % k` |
| Using index as value but needing count | Subarray sum count problem | Store count, not index |
| Not handling overflow | Prefix sum exceeds int range | Use `long` for prefix sum |
| ConcurrentModificationException | Removing from map while iterating | Use iterator or collect then remove |

### Performance Checkpoints
- [ ] `HashMap` for O(1) average lookup vs `TreeMap` O(log n) only when sorting needed
- [ ] `int[26]` instead of `HashMap<Character, Integer>` for a-z characters
- [ ] `computeIfAbsent` for clean map-of-lists construction
- [ ] `merge` for incrementing counters: `map.merge(key, 1, Integer::sum)`
- [ ] `containsKey` + `get` = two lookups; `get` + null check = one lookup

### Testing Your Solution
Always test with:
1. `[]` — empty array
2. `[1]` — single element
3. `[1, 1, 1]` — all same
4. `[1, 2, 3]` — all different
5. `[0, 0, 0]` with target `0` — zeros
6. `[-1, 1, -1, 1]` — alternating negatives
7. `[Integer.MAX_VALUE, 1]` — overflow test (if summing)
8. Maximum length input from constraints

### HashMap Methods Cheat Sheet
```java
map.get(key)                    // null if absent
map.getOrDefault(key, 0)        // 0 if absent
map.put(key, value)             // overwrite
map.putIfAbsent(key, value)     // only if absent
map.containsKey(key)            // boolean
map.remove(key)                 // returns old value
map.merge(key, 1, Integer::sum) // increment counter
map.computeIfAbsent(key, k -> new ArrayList<>()).add(val) // add to list
map.compute(key, (k, v) -> v == null ? 1 : v + 1) // compute new value
map.entrySet()                  // iterate key-value pairs
map.keySet()                    // iterate keys
map.values()                    // iterate values
map.size()                      // number of entries
map.isEmpty()                   // check empty
```
