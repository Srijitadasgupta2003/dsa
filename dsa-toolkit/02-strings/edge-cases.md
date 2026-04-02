# String Edge Case Checklist

## Before Writing Any String Solution, Check These

### Empty / Null Input
- [ ] Empty string `""`
- [ ] Single character `"a"`
- [ ] String with only whitespace `"   "`
- [ ] Null string (if allowed by problem)

### Length Variations
- [ ] Both strings are empty
- [ ] One string is empty, the other is not
- [ ] Both strings have length 1
- [ ] Very long string (10^5+ characters) — check for TLE

### Character Set
- [ ] All characters are the same `"aaaaa"`
- [ ] All characters are unique `"abcdef"`
- [ ] Mix of uppercase and lowercase — case sensitivity?
- [ ] Digits in string `"a1b2c3"`
- [ ] Special characters and spaces `"hello world!"`
- [ ] Unicode / non-ASCII characters (usually not in LeetCode, but worth asking)

### Sliding Window Specific
- [ ] Window size `k` is larger than string length
- [ ] Window size `k` is 0
- [ ] Window size `k` equals string length
- [ ] The entire string is the answer (window never shrinks)
- [ ] No valid window exists (should return 0 or empty)

### Two Pointer Specific
- [ ] Pointers meet in the middle (odd length)
- [ ] Pointers cross (even length)
- [ ] First or last character needs skipping
- [ ] All characters skipped (e.g., all non-alphanumeric)

### Frequency / Hashing Specific
- [ ] Character not present in frequency map
- [ ] Character count becomes 0 (remove from map vs leave as 0)
- [ ] Negative counts (when incrementing and decrementing same array)

### Palindrome Specific
- [ ] Single character is always a palindrome
- [ ] Even vs odd length palindromes
- [ ] Palindrome with spaces/punctuation `"A man, a plan, a canal: Panama"`
- [ ] String is already a palindrome

### Substring Search Specific
- [ ] Pattern longer than text
- [ ] Pattern equals text
- [ ] Pattern appears at start / end of text
- [ ] Pattern appears multiple times (overlapping?)
- [ ] Pattern not found at all

### Anagram Specific
- [ ] Strings of different lengths — cannot be anagrams
- [ ] Empty strings are anagrams of each other
- [ ] Same string is an anagram of itself
- [ ] Characters with count 0 in frequency array

### Common Pitfalls

| Pitfall | Example | Fix |
|---|---|---|
| Off-by-one in substring | `s.substring(i, j)` excludes `j` | Always verify bounds |
| Forgetting to remove from window | Sliding window never shrinks | Decrement freq, check for 0 |
| Comparing strings with `==` | `"abc" == new String("abc")` is false | Use `.equals()` |
| Not handling case sensitivity | `'A' != 'a'` | Use `Character.toLowerCase()` |
| Using string concatenation in loop | O(n^2) time | Use `StringBuilder` |
| `charAt` out of bounds | `s.charAt(s.length())` | Always check `< s.length()` |
| Integer overflow in Rabin-Karp | Hash grows large | Use modulo arithmetic |
| Not resetting between test cases | Stale data in arrays/maps | Reinitialize inside loop |

### Performance Checkpoints
- [ ] `StringBuilder` instead of string concatenation in loops
- [ ] `char[]` array instead of `String` for frequent character access
- [ ] `int[26]` instead of `HashMap<Character, Integer>` for lowercase-only
- [ ] Single pass where possible (avoid nested loops)
- [ ] Early termination when answer is found

### Testing Your Solution
Always test with:
1. `""` — empty string
2. `"a"` — single character
3. `"aaaaa"` — all same
4. `"abcde"` — all unique
5. `"abababab"` — repeating pattern
6. Maximum length input from constraints
7. The example given in the problem
