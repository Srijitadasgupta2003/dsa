# Trie Patterns

## Pattern 1: "Insert and search words"
**Logic**: Build trie, traverse character by character
**Code**: Template #1
**Blanks**: None
**Key**: `isEnd` marks complete words vs just prefixes

## Pattern 2: "Search with wildcards"
**Logic**: DFS through trie when '.' encountered
**Code**: Template #2
**Blanks**: None
**Key**: `if (c == '.')` → try all 26 children

## Pattern 3: "Find multiple words in grid"
**Logic**: Build trie from words, DFS grid + trie simultaneously
**Code**: Template #3
**Blanks**: None
**Key**: `node.word = null` after finding to avoid duplicates
