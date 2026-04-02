# Greedy Templates

## 1. Activity Selection / Non-overlapping Intervals
Use when: Select maximum non-overlapping intervals
```java
int eraseOverlapIntervals(int[][] intervals) {
    Arrays.sort(intervals, (a, b) -> a[1] - b[1]); // sort by END time
    int count = 0;
    int end = Integer.MIN_VALUE;
    for (int[] interval : intervals) {
        if (interval[0] >= end) {
            end = interval[1]; // keep this interval
        } else {
            count++; // remove this interval
        }
    }
    return count;
}
```

## 2. Jump Game (can reach end?)
```java
boolean canJump(int[] nums) {
    int maxReach = 0;
    for (int i = 0; i < nums.length; i++) {
        if (i > maxReach) return false;
        maxReach = Math.max(maxReach, i + nums[i]);
    }
    return true;
}
```

## 3. Jump Game II (min jumps to reach end)
```java
int jump(int[] nums) {
    int jumps = 0, curEnd = 0, farthest = 0;
    for (int i = 0; i < nums.length - 1; i++) {
        farthest = Math.max(farthest, i + nums[i]);
        if (i == curEnd) {
            jumps++;
            curEnd = farthest;
        }
    }
    return jumps;
}
```

## 4. Gas Station (circular tour)
```java
int canCompleteCircuit(int[] gas, int[] cost) {
    int totalTank = 0, currTank = 0, start = 0;
    for (int i = 0; i < gas.length; i++) {
        totalTank += gas[i] - cost[i];
        currTank += gas[i] - cost[i];
        if (currTank < 0) {
            start = i + 1;
            currTank = 0;
        }
    }
    return totalTank >= 0 ? start : -1;
}
```

## 5. Partition Labels
```java
List<Integer> partitionLabels(String s) {
    int[] lastIndex = new int[26];
    for (int i = 0; i < s.length(); i++) lastIndex[s.charAt(i) - 'a'] = i;
    List<Integer> result = new ArrayList<>();
    int start = 0, end = 0;
    for (int i = 0; i < s.length(); i++) {
        end = Math.max(end, lastIndex[s.charAt(i) - 'a']);
        if (i == end) {
            result.add(end - start + 1);
            start = i + 1;
        }
    }
    return result;
}
```

## 6. Job Sequencing with Deadlines
Use when: Maximize profit with deadlines (GATE algorithm)
```java
int jobSequencing(int[][] jobs) {
    // jobs[i] = {profit, deadline}
    Arrays.sort(jobs, (a, b) -> b[0] - a[0]); // sort by profit descending
    int maxDeadline = 0;
    for (int[] job : jobs) maxDeadline = Math.max(maxDeadline, job[1]);
    int[] slots = new int[maxDeadline + 1];
    Arrays.fill(slots, -1);
    int totalProfit = 0;
    for (int[] job : jobs) {
        for (int t = job[1]; t >= 1; t--) { // find latest available slot
            if (slots[t] == -1) {
                slots[t] = job[0];
                totalProfit += job[0];
                break;
            }
        }
    }
    return totalProfit;
}
```

## 7. Huffman Coding (Greedy Tree Building)
Use when: Optimal prefix-free encoding (GATE algorithm)
```java
void huffmanCoding(char[] chars, int[] freq) {
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
    for (int i = 0; i < chars.length; i++) pq.offer(new int[]{chars[i], freq[i]});
    while (pq.size() > 1) {
        int[] left = pq.poll();
        int[] right = pq.poll();
        int merged = left[1] + right[1];
        pq.offer(new int[]{-1, merged}); // -1 represents internal node
    }
    // pq.peek() is the root of Huffman tree
    // Traverse tree to get codes (0 for left, 1 for right)
}
```

## 8. Hand of Straights
```java
boolean isNStraightHand(int[] hand, int groupSize) {
    if (hand.length % groupSize != 0) return false;
    TreeMap<Integer, Integer> count = new TreeMap<>();
    for (int card : hand) count.put(card, count.getOrDefault(card, 0) + 1);
    while (!count.isEmpty()) {
        int first = count.firstKey();
        for (int i = first; i < first + groupSize; i++) {
            if (!count.containsKey(i)) return false;
            count.put(i, count.get(i) - 1);
            if (count.get(i) == 0) count.remove(i);
        }
    }
    return true;
}
```
