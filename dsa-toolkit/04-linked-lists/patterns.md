# Linked List Patterns

## Pattern 1: "Reverse a linked list"
**Logic**: Swap next pointers one by one (prev, curr, next)
**Code**: Template #1 or #2
**Blanks**: None - this is a pure memorization template
**Key**: Always draw it out: prev→curr→next, flip curr.next to prev

## Pattern 2: "Detect cycle / Find middle / Find kth from end"
**Logic**: Fast moves 2x, slow moves 1x. They meet if cycle exists.
**Code**: Template #3 or #4
**Blanks**: Initial positions of slow and fast
**Key**: `fast != null && fast.next != null` - always check both!

## Pattern 3: "Merge two sorted lists"
**Logic**: Compare heads, attach smaller, advance that pointer
**Code**: Template #5
**Blanks**: None
**Key**: `curr.next = (l1 != null) ? l1 : l2;` - attach remaining

## Pattern 4: "Remove node at position from end"
**Logic**: Fast pointer n steps ahead, then move both until fast hits null
**Code**: Template #6
**Blanks**: How many steps to advance fast first
**Key**: Use dummy node to handle head removal

## Pattern 5: "Reorder / rearrange list"
**Logic**: Find middle → Reverse second half → Merge
**Code**: Template #7
**Blanks**: None - it's 3 steps combined
**Key**: Always use dummy node, always handle edge cases

## Pattern 6: "Add numbers as linked lists"
**Logic**: Traverse both, add digits with carry
**Code**: Template #8
**Blanks**: None
**Key**: `while (l1 != null || l2 != null || carry != 0)` - handle carry at end

## Pattern 7: "Deep copy with random pointers"
**Logic**: HashMap old→new, then set next and random
**Code**: Template #9
**Blanks**: None
**Key**: Two passes - first create nodes, then set pointers

## When to use Dummy Node
ALWAYS use dummy node when:
- You might modify the head
- You're building a new list
- You need to return a different head than input