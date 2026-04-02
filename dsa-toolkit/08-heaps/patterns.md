# Heap Patterns

## Pattern 1: "Find Kth largest/smallest"
**Logic**: Min heap of size k (for kth largest), max heap of size k (for kth smallest)
**Code**: Template #3
**Blanks**: None
**Key**: Min heap for kth largest → keeps k largest elements

## Pattern 2: "Top K frequent elements"
**Logic**: HashMap count + Min heap of size k
**Code**: Template #4
**Blanks**: None
**Key**: Heap stores {element, frequency}, sort by frequency

## Pattern 3: "Merge K sorted sequences"
**Logic**: Min heap with heads of all sequences
**Code**: Template #6
**Blanks**: None
**Key**: Always poll smallest, offer next from that sequence

## Pattern 4: "K closest/farthest points"
**Logic**: Max heap of size k (for k closest)
**Code**: Template #5
**Blanks**: None
**Key**: Max heap removes the farthest when size > k

## Pattern 5: "Find median in stream"
**Logic**: Two heaps - max heap (lower half) + min heap (upper half)
**Code**: Template #8
**Blanks**: None
**Key**: Keep maxHeap.size() >= minHeap.size()

## Pattern 6: "Task scheduling with cooldown"
**Logic**: Max heap by frequency, simulate time steps
**Code**: Template #7
**Blanks**: None
**Key**: Add back to heap after cooldown period

## When to Use Min vs Max Heap
- **Min heap**: Kth largest, merge k sorted, top k frequent
- **Max heap**: Kth smallest, k closest (when k is small)
- **Two heaps**: Median finding
