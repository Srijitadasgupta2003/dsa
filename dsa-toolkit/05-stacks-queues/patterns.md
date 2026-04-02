# Stack & Queue Patterns

## Pattern 1: "Check if valid / balanced"
**Logic**: Push opening, pop when closing matches
**Code**: Template #1 (Valid Parentheses)
**Blanks**: The matching condition
**Key**: `stack.isEmpty() || stack.pop() != expected`

## Pattern 2: "Next greater / smaller element"
**Logic**: Monotonic stack - pop while current is greater/smaller
**Code**: Template #2
**Blanks**: The comparison operator (< or >)
**Key**: Stack stores INDICES, not values

## Pattern 3: "Find max area in histogram"
**Logic**: Monotonic stack, calculate area when popping
**Code**: Template #7
**Blanks**: Width calculation
**Key**: `w = stack.isEmpty() ? i : i - stack.peek() - 1`

## Pattern 4: "Get min/max in O(1)"
**Logic**: Auxiliary stack tracking min/max
**Code**: Template #4 (Min Stack)
**Blanks**: None
**Key**: `minStack.push(Math.min(val, minStack.peek()))`

## Pattern 5: "Implement queue using stacks"
**Logic**: Two stacks - one for push, one for pop
**Code**: Template #5
**Blanks**: None
**Key**: Transfer only when `out` is empty

## Pattern 6: "Car Fleet / Time to reach target"
**Logic**: Sort + stack, count fleets
**Code**: Similar to monotonic stack
**Blanks**: The fleet merging condition
**Key**: If car arrives earlier but is slower, it catches up