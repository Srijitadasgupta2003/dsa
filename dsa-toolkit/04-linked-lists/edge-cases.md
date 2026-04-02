# Linked List Edge Cases Checklist

## Input
- [ ] `head == null` (empty list)
- [ ] Single node (`head.next == null`)
- [ ] Two nodes
- [ ] Very long list (10^4+ nodes)

## Cycle Detection
- [ ] No cycle
- [ ] Cycle at head (head points to itself)
- [ ] Cycle in middle
- [ ] Cycle at tail (last node points to first)
- [ ] Two nodes with cycle

## Reversal
- [ ] Reverse entire list
- [ ] Reverse single node
- [ ] Reverse null
- [ ] Reverse portion of list (check boundaries)

## Merge
- [ ] One list is null
- [ ] Both lists null
- [ ] Lists of different lengths
- [ ] All elements in one list smaller than other

## Removal
- [ ] Remove head (n = length)
- [ ] Remove tail (n = 1)
- [ ] Remove from single-element list
- [ ] Remove middle node

## Addition
- [ ] Different lengths (one list longer)
- [ ] Carry at the end (999 + 1 = 1000)
- [ ] Both lists null
- [ ] One list null

## General
- [ ] Always check `curr != null` before `curr.next`
- [ ] Always handle `head` modification (use dummy node)
- [ ] Remember to set `lastNode.next = null` when removing