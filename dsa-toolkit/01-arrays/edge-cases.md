# Array Edge Cases Checklist

Before submitting ANY array problem, check:

## Input Size
- [ ] Empty array (`nums.length == 0`)
- [ ] Single element (`nums.length == 1`)
- [ ] Two elements (`nums.length == 2`)
- [ ] Very large array (10^5+ elements) - check time complexity

## Values
- [ ] All elements same `[1,1,1,1]`
- [ ] All negative numbers `[-1,-2,-3]`
- [ ] Mix of positive and negative
- [ ] Zeros in array `[0,0,0]`
- [ ] Integer overflow (`nums[i] * nums[j]` can overflow, use `long`)

## Sorted Array Specific
- [ ] Already sorted ascending
- [ ] Already sorted descending
- [ ] Target at first position
- [ ] Target at last position
- [ ] Target not in array

## Sliding Window Specific
- [ ] Window size = array length
- [ ] Window size = 1
- [ ] All elements satisfy condition
- [ ] No elements satisfy condition

## Binary Search Specific
- [ ] Target is first element
- [ ] Target is last element
- [ ] Target doesn't exist
- [ ] Duplicates of target exist
- [ ] `mid` calculation: use `left + (right - left) / 2` NOT `(left + right) / 2` (overflow!)

## Interval Specific
- [ ] Single interval
- [ ] No overlap at all
- [ ] Complete overlap `[1,10]` and `[2,5]`
- [ ] Touching intervals `[1,2]` and `[2,3]`
