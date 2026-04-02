# String Templates - Java

## 1. Fixed Sliding Window

Use when window size `k` is given.

```java
public int fixedSlidingWindow(String s, int k) {
    int[] freq = new int[26];
    int left = 0, maxLen = 0;

    for (int right = 0; right < s.length(); right++) {
        freq[s.charAt(right) - 'a']++;

        // Shrink window when it exceeds size k
        while (right - left + 1 > k) {
            freq[s.charAt(left) - 'a']--;
            left++;
        }

        // Process window (e.g., track max length, valid window, etc.)
        if (right - left + 1 == k) {
            // Window of size k is ready
            maxLen = Math.max(maxLen, right - left + 1);
        }
    }
    return maxLen;
}
```

## 2. Variable Sliding Window (Shrink When Invalid)

Use when you need the shortest/longest window satisfying a condition.

```java
public int variableSlidingWindow(String s) {
    Map<Character, Integer> window = new HashMap<>();
    int left = 0, minLen = Integer.MAX_VALUE;

    for (int right = 0; right < s.length(); right++) {
        char c = s.charAt(right);
        window.put(c, window.getOrDefault(c, 0) + 1);

        // Shrink while window is valid — find minimum
        while (/* window is valid */) {
            minLen = Math.min(minLen, right - left + 1);
            char leftChar = s.charAt(left);
            window.put(leftChar, window.get(leftChar) - 1);
            if (window.get(leftChar) == 0) window.remove(leftChar);
            left++;
        }
    }
    return minLen == Integer.MAX_VALUE ? 0 : minLen;
}
```

## 3. Anagram Check

```java
// O(n) time, O(1) space
public boolean isAnagram(String s, String t) {
    if (s.length() != t.length()) return false;

    int[] freq = new int[26];
    for (int i = 0; i < s.length(); i++) {
        freq[s.charAt(i) - 'a']++;
        freq[t.charAt(i) - 'a']--;
    }
    for (int count : freq) {
        if (count != 0) return false;
    }
    return true;
}
```

## 4. Valid Anagram (Fixed-Size Sliding Window)

Use when checking if any permutation of `p` exists in `s` as a substring.

```java
public List<Integer> findAnagrams(String s, String p) {
    List<Integer> result = new ArrayList<>();
    if (s.length() < p.length()) return result;

    int[] pFreq = new int[26];
    int[] sFreq = new int[26];
    int windowSize = p.length();

    for (char c : p.toCharArray()) pFreq[c - 'a']++;

    for (int right = 0; right < s.length(); right++) {
        sFreq[s.charAt(right) - 'a']++;

        // Shrink window
        if (right >= windowSize) {
            sFreq[s.charAt(right - windowSize) - 'a']--;
        }

        // Check match
        if (Arrays.equals(pFreq, sFreq)) {
            result.add(right - windowSize + 1);
        }
    }
    return result;
}
```

## 5. Palindrome Check

```java
// Two-pointer approach — O(n) time, O(1) space
public boolean isPalindrome(String s) {
    int left = 0, right = s.length() - 1;
    while (left < right) {
        while (left < right && !Character.isLetterOrDigit(s.charAt(left))) left++;
        while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--;
        if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
            return false;
        }
        left++;
        right--;
    }
    return true;
}

// Expand around center — for longest palindromic substring
public String longestPalindrome(String s) {
    int start = 0, maxLen = 1;

    for (int i = 0; i < s.length(); i++) {
        // Odd length
        int len1 = expandAroundCenter(s, i, i);
        // Even length
        int len2 = expandAroundCenter(s, i, i + 1);
        int len = Math.max(len1, len2);
        if (len > maxLen) {
            maxLen = len;
            start = i - (len - 1) / 2;
        }
    }
    return s.substring(start, start + maxLen);
}

private int expandAroundCenter(String s, int left, int right) {
    while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
        left--;
        right++;
    }
    return right - left - 1;
}
```

## 6. Minimum Window Substring (LeetCode 76)

Find the smallest substring of `s` containing all characters of `t`.

```java
public String minWindow(String s, String t) {
    if (s.length() < t.length()) return "";

    int[] need = new int[128];
    for (char c : t.toCharArray()) need[c]++;

    int left = 0, count = 0, minLen = Integer.MAX_VALUE, start = 0;

    for (int right = 0; right < s.length(); right++) {
        if (need[s.charAt(right)] > 0) count++;
        need[s.charAt(right)]--;

        // Try to shrink when all chars are matched
        while (count == t.length()) {
            if (right - left + 1 < minLen) {
                minLen = right - left + 1;
                start = left;
            }
            need[s.charAt(left)]++;
            if (need[s.charAt(left)] > 0) count--;
            left++;
        }
    }
    return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
}
```

## 7. Encode and Decode Strings (LeetCode 271)

```java
public class Codec {

    // Encode: "abc", "def" -> "3#abc3#def"
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }

    // Decode: "3#abc3#def" -> ["abc", "def"]
    public List<String> decode(String s) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while (i < s.length()) {
            int j = i;
            while (s.charAt(j) != '#') j++;
            int len = Integer.parseInt(s.substring(i, j));
            result.add(s.substring(j + 1, j + 1 + len));
            i = j + 1 + len;
        }
        return result;
    }
}
```

## 8. Permutation in String (LeetCode 567)

Check if any permutation of `s1` is a substring of `s2`.

```java
public boolean checkInclusion(String s1, String s2) {
    if (s1.length() > s2.length()) return false;

    int[] s1Freq = new int[26];
    int[] s2Freq = new int[26];
    int n = s1.length();

    for (char c : s1.toCharArray()) s1Freq[c - 'a']++;

    for (int i = 0; i < s2.length(); i++) {
        s2Freq[s2.charAt(i) - 'a']++;

        if (i >= n) {
            s2Freq[s2.charAt(i - n) - 'a']--;
        }

        if (Arrays.equals(s1Freq, s2Freq)) return true;
    }
    return false;
}
```

## 9. Longest Substring Without Repeating Characters (LeetCode 3)

```java
public int lengthOfLongestSubstring(String s) {
    Set<Character> seen = new HashSet<>();
    int left = 0, maxLen = 0;

    for (int right = 0; right < s.length(); right++) {
        while (seen.contains(s.charAt(right))) {
            seen.remove(s.charAt(left));
            left++;
        }
        seen.add(s.charAt(right));
        maxLen = Math.max(maxLen, right - left + 1);
    }
    return maxLen;
}
```

## 10. Group Anagrams (LeetCode 49)

```java
public List<List<String>> groupAnagrams(String[] strs) {
    Map<String, List<String>> map = new HashMap<>();
    for (String s : strs) {
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        String key = new String(chars);
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
    }
    return new ArrayList<>(map.values());
}

// Optimized: count-based key — O(n*k) instead of O(n*k*logk)
public List<List<String>> groupAnagramsOptimized(String[] strs) {
    Map<String, List<String>> map = new HashMap<>();
    for (String s : strs) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) count[c - 'a']++;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            sb.append(count[i]).append('#');
        }
        String key = sb.toString();
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
    }
    return new ArrayList<>(map.values());
}
```

## 11. Longest Repeating Character Replacement (LeetCode 424)

```java
public int characterReplacement(String s, int k) {
    int[] count = new int[26];
    int left = 0, maxFreq = 0, maxLen = 0;

    for (int right = 0; right < s.length(); right++) {
        count[s.charAt(right) - 'A']++;
        maxFreq = Math.max(maxFreq, count[s.charAt(right) - 'A']);

        // If we need more than k replacements, shrink
        while ((right - left + 1) - maxFreq > k) {
            count[s.charAt(left) - 'A']--;
            left++;
        }
        maxLen = Math.max(maxLen, right - left + 1);
    }
    return maxLen;
}
```
