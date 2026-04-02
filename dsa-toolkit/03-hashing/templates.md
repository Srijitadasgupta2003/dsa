# Hashing Templates - Java

## 1. Frequency Count

```java
// HashMap — works for any type
public Map<Character, Integer> frequencyCount(String s) {
    Map<Character, Integer> freq = new HashMap<>();
    for (char c : s.toCharArray()) {
        freq.merge(c, 1, Integer::sum);
    }
    return freq;
}

// Array — faster for known small character sets
public int[] frequencyCountArray(String s) {
    int[] freq = new int[26];
    for (char c : s.toCharArray()) freq[c - 'a']++;
    return freq;
}

// Integer array frequency
public Map<Integer, Integer> frequencyCountInt(int[] nums) {
    Map<Integer, Integer> freq = new HashMap<>();
    for (int n : nums) {
        freq.merge(n, 1, Integer::sum);
    }
    return freq;
}
```

## 2. Two Sum — HashMap (LeetCode 1)

```java
public int[] twoSum(int[] nums, int target) {
    Map<Integer, Integer> seen = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
        int complement = target - nums[i];
        if (seen.containsKey(complement)) {
            return new int[]{seen.get(complement), i};
        }
        seen.put(nums[i], i);
    }
    return new int[]{-1, -1};
}
```

**Variation — Two Sum II (sorted array, LeetCode 167):**
```java
public int[] twoSumSorted(int[] numbers, int target) {
    int left = 0, right = numbers.length - 1;
    while (left < right) {
        int sum = numbers[left] + numbers[right];
        if (sum == target) return new int[]{left + 1, right + 1};
        else if (sum < target) left++;
        else right--;
    }
    return new int[]{-1, -1};
}
```

## 3. Group By — HashMap of Lists

```java
// Group anagrams by sorted key
public List<List<String>> groupAnagrams(String[] strs) {
    Map<String, List<String>> groups = new HashMap<>();
    for (String s : strs) {
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        String key = new String(chars);
        groups.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
    }
    return new ArrayList<>(groups.values());
}

// Generic group-by pattern
public <K, V> Map<K, List<V>> groupBy(List<V> items, Function<V, K> keyExtractor) {
    Map<K, List<V>> groups = new HashMap<>();
    for (V item : items) {
        K key = keyExtractor.apply(item);
        groups.computeIfAbsent(key, k -> new ArrayList<>()).add(item);
    }
    return groups;
}
```

## 4. Valid Sudoku (LeetCode 36)

```java
public boolean isValidSudoku(char[][] board) {
    Set<String> seen = new HashSet<>();
    for (int i = 0; i < 9; i++) {
        for (int j = 0; j < 9; j++) {
            if (board[i][j] == '.') continue;
            char num = board[i][j];
            if (!seen.add(num + " in row " + i) ||
                !seen.add(num + " in col " + j) ||
                !seen.add(num + " in box " + i/3 + "-" + j/3)) {
                return false;
            }
        }
    }
    return true;
}

// Cleaner version with sets
public boolean isValidSudokuV2(char[][] board) {
    Set<Character>[] rows = new Set[9];
    Set<Character>[] cols = new Set[9];
    Set<Character>[] boxes = new Set[9];
    for (int i = 0; i < 9; i++) {
        rows[i] = new HashSet<>();
        cols[i] = new HashSet<>();
        boxes[i] = new HashSet<>();
    }

    for (int i = 0; i < 9; i++) {
        for (int j = 0; j < 9; j++) {
            if (board[i][j] == '.') continue;
            char num = board[i][j];
            int boxIdx = (i / 3) * 3 + j / 3;
            if (!rows[i].add(num) || !cols[j].add(num) || !boxes[boxIdx].add(num)) {
                return false;
            }
        }
    }
    return true;
}
```

## 5. Longest Consecutive Sequence (LeetCode 128)

```java
// O(n) using HashSet
public int longestConsecutive(int[] nums) {
    Set<Integer> set = new HashSet<>();
    for (int n : nums) set.add(n);

    int maxLen = 0;
    for (int n : set) {
        // Only start counting from the beginning of a sequence
        if (!set.contains(n - 1)) {
            int current = n;
            int len = 1;
            while (set.contains(current + 1)) {
                current++;
                len++;
            }
            maxLen = Math.max(maxLen, len);
        }
    }
    return maxLen;
}
```

## 6. Subarray Sum Equals K (LeetCode 560)

```java
// Prefix sum + HashMap — O(n)
public int subarraySum(int[] nums, int k) {
    Map<Integer, Integer> prefixCount = new HashMap<>();
    prefixCount.put(0, 1); // Empty prefix
    int sum = 0, count = 0;

    for (int num : nums) {
        sum += num;
        // If (sum - k) exists, there's a subarray ending here with sum k
        count += prefixCount.getOrDefault(sum - k, 0);
        prefixCount.merge(sum, 1, Integer::sum);
    }
    return count;
}
```

## 7. Contains Duplicate

```java
// LeetCode 217 — any duplicate?
public boolean containsDuplicate(int[] nums) {
    Set<Integer> seen = new HashSet<>();
    for (int n : nums) {
        if (!seen.add(n)) return true;
    }
    return false;
}

// LeetCode 219 — duplicate within distance k
public boolean containsNearbyDuplicate(int[] nums, int k) {
    Map<Integer, Integer> indexMap = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
        if (indexMap.containsKey(nums[i]) && i - indexMap.get(nums[i]) <= k) {
            return true;
        }
        indexMap.put(nums[i], i);
    }
    return false;
}

// LeetCode 220 — duplicate within distance k AND value diff <= t
// (Uses TreeSet with sliding window — O(n log k))
public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
    TreeSet<Long> set = new TreeSet<>();
    for (int i = 0; i < nums.length; i++) {
        Long floor = set.floor((long) nums[i] + valueDiff);
        Long ceil = set.ceiling((long) nums[i] - valueDiff);
        if (floor != null && ceil != null) return true;
        set.add((long) nums[i]);
        if (i >= indexDiff) set.remove((long) nums[i - indexDiff]);
    }
    return false;
}
```

## 8. Majority Element (LeetCode 169)

```java
// HashMap approach — O(n) time, O(n) space
public int majorityElement(int[] nums) {
    Map<Integer, Integer> count = new HashMap<>();
    int threshold = nums.length / 2;
    for (int n : nums) {
        count.merge(n, 1, Integer::sum);
        if (count.get(n) > threshold) return n;
    }
    return -1;
}

// Boyer-Moore Voting — O(n) time, O(1) space
public int majorityElementOptimal(int[] nums) {
    int candidate = 0, votes = 0;
    for (int n : nums) {
        if (votes == 0) candidate = n;
        votes += (n == candidate) ? 1 : -1;
    }
    return candidate;
}
```

## 9. Top K Frequent Elements (LeetCode 347)

```java
// Bucket Sort — O(n)
public int[] topKFrequent(int[] nums, int k) {
    Map<Integer, Integer> freq = new HashMap<>();
    for (int n : nums) freq.merge(n, 1, Integer::sum);

    // Bucket: index = frequency, value = list of numbers
    List<Integer>[] buckets = new List[nums.length + 1];
    for (int key : freq.keySet()) {
        int f = freq.get(key);
        if (buckets[f] == null) buckets[f] = new ArrayList<>();
        buckets[f].add(key);
    }

    int[] result = new int[k];
    int idx = 0;
    for (int i = buckets.length - 1; i >= 0 && idx < k; i--) {
        if (buckets[i] != null) {
            for (int num : buckets[i]) {
                result[idx++] = num;
                if (idx == k) return result;
            }
        }
    }
    return result;
}
```

## 10. Intersection of Two Arrays (LeetCode 349)

```java
public int[] intersection(int[] nums1, int[] nums2) {
    Set<Integer> set1 = new HashSet<>();
    for (int n : nums1) set1.add(n);

    Set<Integer> result = new HashSet<>();
    for (int n : nums2) {
        if (set1.contains(n)) result.add(n);
    }

    return result.stream().mapToInt(Integer::intValue).toArray();
}
```

## 11. Ransom Note (LeetCode 383)

```java
public boolean canConstruct(String ransomNote, String magazine) {
    int[] freq = new int[26];
    for (char c : magazine.toCharArray()) freq[c - 'a']++;
    for (char c : ransomNote.toCharArray()) {
        if (--freq[c - 'a'] < 0) return false;
    }
    return true;
}
```

## 12. Jewels and Stones (LeetCode 771)

```java
public int numJewelsInStones(String jewels, String stones) {
    Set<Character> jewelSet = new HashSet<>();
    for (char c : jewels.toCharArray()) jewelSet.add(c);
    int count = 0;
    for (char c : stones.toCharArray()) {
        if (jewelSet.contains(c)) count++;
    }
    return count;
}
```

## 13. Four Sum II (LeetCode 454)

```java
// Count tuples where A[i] + B[j] + C[k] + D[l] == 0
public int fourSumCount(int[] A, int[] B, int[] C, int[] D) {
    Map<Integer, Integer> abSum = new HashMap<>();
    for (int a : A)
        for (int b : B)
            abSum.merge(a + b, 1, Integer::sum);

    int count = 0;
    for (int c : C)
        for (int d : D)
            count += abSum.getOrDefault(-(c + d), 0);

    return count;
}
```

## 14. Continuous Subarray Sum (LeetCode 523)

```java
// Prefix sum with modulo — find subarray with sum divisible by k
public boolean checkSubarraySum(int[] nums, int k) {
    Map<Integer, Integer> modIndex = new HashMap<>();
    modIndex.put(0, -1); // mod 0 at index -1
    int prefixSum = 0;

    for (int i = 0; i < nums.length; i++) {
        prefixSum += nums[i];
        int mod = prefixSum % k;
        if (modIndex.containsKey(mod)) {
            if (i - modIndex.get(mod) >= 2) return true;
        } else {
            modIndex.put(mod, i);
        }
    }
    return false;
}
```
