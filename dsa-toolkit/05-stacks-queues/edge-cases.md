# Stack & Queue Edge Cases Checklist

## Input
- [ ] Empty string / empty array
- [ ] Single element
- [ ] All same elements
- [ ] Already sorted (ascending/descending)

## Parentheses
- [ ] All opening `(((()`
- [ ] All closing `)))))`
- [ ] Single pair `()`
- [ ] Nested `((((()))))`
- [ ] Mixed types `([{]})`

## Monotonic Stack
- [ ] Monotonically increasing input
- [ ] Monotonically decreasing input
- [ ] Single element
- [ ] Duplicates in array
- [ ] Last element is the greatest/smallest

## Min Stack
- [ ] Push, getMin immediately
- [ ] Push duplicate minimums
- [ ] Pop the minimum
- [ ] Multiple getMin calls

## General
- [ ] `stack.peek()` on empty stack → exception
- [ ] `stack.pop()` on empty stack → exception
- [ ] Always check `!stack.isEmpty()` before peek/pop