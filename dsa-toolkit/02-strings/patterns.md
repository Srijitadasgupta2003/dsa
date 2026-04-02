# String Patterns - Mapping Logic to Code

## Pattern 1: Character Frequency Counting

**When:** Anagrams, character matching, frequency-based problems.

```java
// Array for lowercase letters — O(1) access, O(26) space
int[] freq = new int[26];
for (char c : s.toCharArray()) freq[c - 'a']++;

// HashMap for any character set
Map<Character, Integer> freqMap = new HashMap<>();
for (char c : s.toCharArray()) freqMap.merge(c, 1, Integer::sum);
```

**Key insight:** Arrays are faster than HashMaps when the character set is small and known (a-z, A-Z, ASCII).

---

## Pattern 2: Two Pointers on Strings

**When:** Palindrome validation, comparing two strings, in-place modification.

```java
int left = 0, right = s.length() - 1;
while (left < right) {
    // Skip non-relevant characters
    while (left < right && !isValid(s.charAt(left))) left++;
    while (left < right && !isValid(s.charAt(right))) right--;

    if (s.charAt(left) != s.charAt(right)) return false;

    left++;
    right--;
}
```

**Variations:**
- Expand around center (longest palindrome substring)
- Compare prefix and suffix

---

## Pattern 3: Sliding Window — Fixed Size

**When:** Window size `k` is given. Substring/subarray of exact length.

```
Template:
for (right = 0; right < n; right++) {
    add s[right] to window
    if (right >= k) remove s[right-k] from window
    process window if ready
}
```

---

## Pattern 4: Sliding Window — Variable Size

**When:** Find shortest/longest substring satisfying a condition.

**Shortest (shrink when valid):**
```java
for (int right = 0; right < s.length(); right++) {
    // Expand: add s[right]
    while (isValid()) {
        update answer;
        // Shrink: remove s[left], left++
    }
}
```

**Longest (shrink when invalid):**
```java
for (int right = 0; right < s.length(); right++) {
    // Expand: add s[right]
    while (isInvalid()) {
        // Shrink: remove s[left], left++
    }
    update answer;
}
```

---

## Pattern 5: Sliding Window with Character Count

**When:** Anagram problems, minimum window substring, character replacement.

**Key:** Maintain a window frequency array/map and track "matches" or "validity".

```java
int[] need = new int[128];   // what we need
int[] have = new int[128];   // what we have in window
// OR use a single array and adjust:
// Increment when expanding, decrement when shrinking
// Check validity by comparing arrays or counting matches
```

---

## Pattern 6: Substring Search (KMP)

**When:** Finding pattern occurrence in text, repeated pattern detection.

```java
public int[] buildLPS(String pattern) {
    int[] lps = new int[pattern.length()];
    int len = 0, i = 1;
    while (i < pattern.length()) {
        if (pattern.charAt(i) == pattern.charAt(len)) {
            lps[i++] = ++len;
        } else if (len > 0) {
            len = lps[len - 1];
        } else {
            lps[i++] = 0;
        }
    }
    return lps;
}

public int kmpSearch(String text, String pattern) {
    int[] lps = buildLPS(pattern);
    int i = 0, j = 0;
    while (i < text.length()) {
        if (text.charAt(i) == pattern.charAt(j)) {
            i++; j++;
            if (j == pattern.length()) return i - j; // match found
        } else if (j > 0) {
            j = lps[j - 1];
        } else {
            i++;
        }
    }
    return -1;
}
```

---

## Pattern 7: String Reversal / Transformation

**When:** Reverse words, string rotation, removing characters.

```java
// Reverse entire string, then reverse each word
public String reverseWords(String s) {
    char[] chars = s.trim().toCharArray();
    reverse(chars, 0, chars.length - 1);

    int start = 0;
    for (int i = 0; i <= chars.length; i++) {
        if (i == chars.length || chars[i] == ' ') {
            reverse(chars, start, i - 1);
            start = i + 1;
        }
    }
    return new String(chars);
}

private void reverse(char[] chars, int l, int r) {
    while (l < r) {
        char tmp = chars[l]; chars[l] = chars[r]; chars[r] = tmp;
        l++; r--;
    }
}
```

---

## Pattern 8: Encode/Decode / String Parsing

**When:** Serialize/deserialize, custom format parsing, string compression.

```java
// Length-prefix encoding — no delimiter collisions
String encoded = length + "#" + content;

// Parse by reading length first
int delimiter = s.indexOf('#');
int len = Integer.parseInt(s.substring(0, delimiter));
String content = s.substring(delimiter + 1, delimiter + 1 + len);
```

---

## Pattern 9: Trie-Based String Operations

**When:** Prefix matching, autocomplete, word search with dictionary.

```java
class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEnd;
}

class Trie {
    private TrieNode root = new TrieNode();

    public void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int i = c - 'a';
            if (node.children[i] == null) node.children[i] = new TrieNode();
            node = node.children[i];
        }
        node.isEnd = true;
    }

    public boolean search(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int i = c - 'a';
            if (node.children[i] == null) return false;
            node = node.children[i];
        }
        return node.isEnd;
    }

    public boolean startsWith(String prefix) {
        TrieNode node = root;
        for (char c : prefix.toCharArray()) {
            int i = c - 'a';
            if (node.children[i] == null) return false;
            node = node.children[i];
        }
        return true;
    }
}
```

---

## Pattern 10: Dynamic Programming on Strings

**When:** Edit distance, longest common subsequence, interleaving strings.

```java
// Edit Distance (LeetCode 72)
public int minDistance(String word1, String word2) {
    int m = word1.length(), n = word2.length();
    int[][] dp = new int[m + 1][n + 1];

    for (int i = 0; i <= m; i++) dp[i][0] = i;
    for (int j = 0; j <= n; j++) dp[0][j] = j;

    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                dp[i][j] = dp[i - 1][j - 1];
            } else {
                dp[i][j] = 1 + Math.min(dp[i - 1][j - 1],
                           Math.min(dp[i - 1][j], dp[i][j - 1]));
            }
        }
    }
    return dp[m][n];
}
```

---

## Quick Pattern Decision Matrix

| Problem Type | Pattern | Key Indicator |
|---|---|---|
| Anagram / permutation | Frequency count + sliding window | "anagram", "permutation", "contains" |
| Palindrome | Two pointers / expand around center | "palindrome", "mirror" |
| Min/max window | Variable sliding window | "minimum substring", "longest substring" |
| Substring with condition | Sliding window + hash map/set | "without repeating", "at most k distinct" |
| Pattern matching | KMP / Rabin-Karp | "find pattern", "strStr" |
| String transformation | Simulation / stack / two pointers | "reverse", "transform", "compress" |
| Word search / dictionary | Trie + DFS / BFS | "word search", "autocomplete" |
| Edit distance / LCS | 2D DP | "minimum operations", "longest common" |
| Encode/decode | Length-prefix / delimiter | "encode", "decode", "serialize" |
