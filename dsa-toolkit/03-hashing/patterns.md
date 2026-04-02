# Hashing Patterns - Mapping Logic to Code

## Pattern 1: Lookup Table (HashMap/Set for O(1) Search)

**When:** Checking existence, finding complements, deduplication.

```java
// Two Sum: find two numbers that add up to target
Map<Integer, Integer> map = new HashMap<>();
for (int i = 0; i < nums.length; i++) {
    if (map.containsKey(target - nums[i])) {
        return new int[]{map.get(target - nums[i]), i};
    }
    map.put(nums[i], i);
}
```

**Key insight:** Trade O(n^2) nested loops for O(n) time with O(n) extra space.

---

## Pattern 2: Frequency Map

**When:** Counting occurrences, finding most/least frequent, anagram problems.

```java
// Build frequency map
Map<Integer, Integer> freq = new HashMap<>();
for (int n : nums) freq.merge(n, 1, Integer::sum);

// Use it
int mostFrequent = Collections.max(freq.entrySet(), Map.Entry.comparingByValue()).getKey();
```

**Variations:**
- `int[26]` for lowercase letters
- `int[128]` or `int[256]` for ASCII
- `HashMap` for generic types

---

## Pattern 3: Prefix Sum + HashMap

**When:** Subarray sum problems, counting subarrays with a property.

```java
// Subarray sum equals K
Map<Integer, Integer> prefixCount = new HashMap<>();
prefixCount.put(0, 1);
int sum = 0, count = 0;

for (int num : nums) {
    sum += num;
    count += prefixCount.getOrDefault(sum - k, 0);
    prefixCount.merge(sum, 1, Integer::sum);
}
```

**Key insight:** If `prefixSum[j] - prefixSum[i] == k`, then subarray `[i+1, j]` has sum `k`.

---

## Pattern 4: Group By / Bucket

**When:** Grouping items by a property, bucket sort variant.

```java
// Group anagrams by sorted characters
Map<String, List<String>> groups = new HashMap<>();
for (String s : strs) {
    char[] chars = s.toCharArray();
    Arrays.sort(chars);
    groups.computeIfAbsent(new String(chars), k -> new ArrayList<>()).add(s);
}

// Bucket sort for top-K frequent
List<Integer>[] buckets = new List[nums.length + 1];
for (int key : freq.keySet()) {
    int f = freq.get(key);
    if (buckets[f] == null) buckets[f] = new ArrayList<>();
    buckets[f].add(key);
}
```

---

## Pattern 5: Set for Deduplication / Membership

**When:** Remove duplicates, check existence, find unique elements.

```java
// Remove duplicates from array
Set<Integer> seen = new HashSet<>();
int writeIdx = 0;
for (int n : nums) {
    if (seen.add(n)) nums[writeIdx++] = n;
}

// Find unique element
int unique = 0;
for (int n : nums) unique ^= n;

// Check if all characters unique
Set<Character> seen = new HashSet<>();
for (char c : s.toCharArray()) {
    if (!seen.add(c)) return false;
}
```

---

## Pattern 6: Ordered Map (TreeMap / LinkedHashMap)

**When:** Need sorted keys or insertion-order iteration.

```java
// TreeMap — sorted keys
TreeMap<Integer, String> sorted = new TreeMap<>();
sorted.put(3, "three");
sorted.put(1, "one");
sorted.floorEntry(2); // key=1, value="one"
sorted.ceilingEntry(2); // key=3, value="three"

// LinkedHashMap — insertion order
LinkedHashMap<String, Integer> ordered = new LinkedHashMap<>();
ordered.put("first", 1);
ordered.put("second", 2);
// Iteration order: first, second
```

---

## Pattern 7: Bidirectional Mapping

**When:** One-to-one mapping in both directions (e.g., Isomorphic Strings).

```java
public boolean isIsomorphic(String s, String t) {
    Map<Character, Character> sToT = new HashMap<>();
    Map<Character, Character> tToS = new HashMap<>();

    for (int i = 0; i < s.length(); i++) {
        char sc = s.charAt(i), tc = t.charAt(i);
        if (sToT.containsKey(sc) && sToT.get(sc) != tc) return false;
        if (tToS.containsKey(tc) && tToS.get(tc) != sc) return false;
        sToT.put(sc, tc);
        tToS.put(tc, sc);
    }
    return true;
}
```

---

## Pattern 8: Sliding Window + HashSet/Map

**When:** "Contains" problems with distance constraints.

```java
// Contains duplicate within distance k
Set<Integer> window = new HashSet<>();
for (int i = 0; i < nums.length; i++) {
    if (i > k) window.remove(nums[i - k - 1]);
    if (!window.add(nums[i])) return true; // duplicate found
}
return false;
```

---

## Pattern 9: Counting with Modulo Arithmetic

**When:** Divisibility conditions on subarray sums.

```java
// Find subarray with sum divisible by k
Map<Integer, Integer> modMap = new HashMap<>();
modMap.put(0, -1);
int sum = 0;
for (int i = 0; i < nums.length; i++) {
    sum = (sum + nums[i]) % k;
    if (modMap.containsKey(sum)) {
        if (i - modMap.get(sum) >= 2) return true;
    } else {
        modMap.put(sum, i);
    }
}
```

---

## Pattern 10: Custom Hash / Serialization

**When:** Using complex objects as keys, interval hashing.

```java
// Hash a pair (used as map key)
// Option 1: Use a string key
String key = i + "," + j;
map.put(key, value);

// Option 2: Use Arrays.hashCode for array keys
int[] key = new int[]{a, b};
map.put(Arrays.toString(key), value);

// Option 3: Record (Java 16+)
record Pair(int x, int y) {}
Map<Pair, Integer> map = new HashMap<>();
```

---

## Quick Pattern Decision Matrix

| Problem Type | Pattern | Key Data Structure |
|---|---|---|
| Find complement / pair | Lookup Table | `HashMap` |
| Count frequencies | Frequency Map | `HashMap` or `int[]` |
| Subarray sum/count | Prefix Sum + HashMap | `HashMap<Integer, Integer>` |
| Group by property | Group By | `HashMap<K, List<V>>` |
| Remove duplicates | Set | `HashSet` |
| Sorted keys needed | Ordered Map | `TreeMap` |
| Insertion order needed | Ordered Map | `LinkedHashMap` |
| Bidirectional mapping | Two Maps | Two `HashMap`s |
| Window with constraint | Sliding Window + Set/Map | `HashSet` / `HashMap` |
| Top-K elements | Bucket Sort or Heap | `List[]` or `PriorityQueue` |
| Divisibility on sum | Prefix Sum + Modulo | `HashMap<Integer, Integer>` |

---

## HashMap vs HashSet vs Array Decision

```
Need frequency?    → int[26] (if small charset) or HashMap
Need existence?    → HashSet
Need index/value?  → HashMap<Value, Index>
Need sorted?       → TreeMap / TreeSet
Need count + key?  → HashMap<Key, Count>
```
