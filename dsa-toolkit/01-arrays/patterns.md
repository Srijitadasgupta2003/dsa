# Array Patterns - Logic → Code Translation

## Pattern 1: "Find pair with sum = target"
**Logic**: Two pointers from both ends (if sorted) or HashMap (if unsorted)
**Code**: See `templates.md` #1 (Two Pointers)
**Blanks to fill**: Comparison logic in the if-else chain
**Key line**: `if (sum == target) return new int[]{left, right};`

## Pattern 2: "Find all triplets with sum = 0"
**Logic**: Fix one element, use two pointers for remaining two
**Code**: See `templates.md` #2 (3Sum)
**Blanks to fill**: Duplicate skipping logic
**Key line**: `if (i > 0 && nums[i] == nums[i-1]) continue;`

## Pattern 3: "Longest/shortest subarray with condition"
**Logic**: Sliding window - expand right, shrink left when condition violated
**Code**: See `templates.md` #3
**Blanks to fill**: The `while` condition for shrinking
**Key line**: `while (condition_violated) { sum -= nums[left]; left++; }`

## Pattern 4: "Maximum/minimum subarray sum"
**Logic**: Kadane's - extend or start fresh at each position
**Code**: See `templates.md` #6
**Blanks to fill**: The `Math.max(nums[i], currentSum + nums[i])` part
**Key line**: `currentSum = Math.max(nums[i], currentSum + nums[i]);`

## Pattern 5: "Search in sorted/rotated array"
**Logic**: Binary search - determine which half is sorted
**Code**: See `templates.md` #7
**Blanks to fill**: The condition to decide left/right half
**Key line**: `if (nums[left] <= nums[mid])` → left half sorted

## Pattern 6: "Count subarrays with sum = k"
**Logic**: Prefix sum + HashMap counting
**Code**: See `templates.md` #5
**Blanks to fill**: The HashMap operations
**Key line**: `count += prefixCount.getOrDefault(sum - k, 0);`

## Pattern 7: "Merge overlapping intervals"
**Logic**: Sort by start, merge if current.start <= prev.end
**Code**: See `templates.md` #9
**Blanks to fill**: Merge condition
**Key line**: `merged.get(merged.size()-1)[1] = Math.max(prev_end, current_end);`

## Pattern 8: "Find minimum/maximum satisfying condition"
**Logic**: Binary search on answer space
**Code**: See `templates.md` #8
**Blanks to fill**: `isFeasible()` method and search range
**Key line**: `if (isFeasible(mid)) right = mid; else left = mid + 1;`
