# Heap Edge Cases Checklist

## Input
- [ ] Empty array/list
- [ ] Single element
- [ ] k = 1
- [ ] k = n (all elements)
- [ ] k > n (error case)

## Values
- [ ] All elements same
- [ ] All elements different
- [ ] Negative numbers
- [ ] Integer overflow (use long for intermediate)

## Stream Problems
- [ ] Single element stream
- [ ] Alternating min/max additions
- [ ] Duplicates in stream

## General
- [ ] Check heap is not empty before poll/peek
- [ ] PriorityQueue doesn't have a decrease-key operation
- [ ] Custom comparator: `(a, b) -> a - b` for min, `(a, b) -> b - a` for max
