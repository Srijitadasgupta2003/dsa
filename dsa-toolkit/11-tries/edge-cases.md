# Trie Edge Cases Checklist

## Input
- [ ] Empty string
- [ ] Single character
- [ ] Very long string
- [ ] All strings have common prefix
- [ ] No common prefix

## Search
- [ ] Word exists exactly
- [ ] Word is prefix of another (search vs startsWith)
- [ ] Word not in trie
- [ ] Empty search string

## Wildcard Search
- [ ] All characters are '.'
- [ ] Single '.' at start/middle/end
- [ ] Pattern longer than any word

## Memory
- [ ] Large number of words (check memory usage)
- [ ] Each node has 26 children (can be optimized with HashMap)
