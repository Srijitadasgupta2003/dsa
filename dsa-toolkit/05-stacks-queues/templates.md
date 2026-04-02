# Stack & Queue Templates

## 1. Valid Parentheses (Stack Pattern)
Use when: Matching brackets, valid sequences
```java
boolean isValid(String s) {
    Stack<Character> stack = new Stack<>();
    Map<Character, Character> map = Map.of(')', '(', '}', '{', ']', '[');
    for (char c : s.toCharArray()) {
        if (map.containsKey(c)) {
            if (stack.isEmpty() || stack.pop() != map.get(c)) return false;
        } else {
            stack.push(c);
        }
    }
    return stack.isEmpty();
}
```

## 2. Monotonic Stack (Next Greater Element)
Use when: Find next greater/smaller element for each item
```java
int[] nextGreaterElement(int[] nums) {
    int[] result = new int[nums.length];
    Arrays.fill(result, -1);
    Stack<Integer> stack = new Stack<>(); // stores indices
    for (int i = 0; i < nums.length; i++) {
        while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
            result[stack.pop()] = nums[i];
        }
        stack.push(i);
    }
    return result;
}
```

## 3. Monotonic Stack - Previous Smaller
Use when: Find previous smaller element
```java
int[] prevSmaller(int[] nums) {
    int[] result = new int[nums.length];
    Arrays.fill(result, -1);
    Stack<Integer> stack = new Stack<>();
    for (int i = 0; i < nums.length; i++) {
        while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
            stack.pop();
        }
        if (!stack.isEmpty()) result[i] = stack.peek();
        stack.push(i);
    }
    return result;
}
```

## 4. Min Stack
Use when: Get minimum in O(1)
```java
class MinStack {
    Stack<Integer> stack = new Stack<>();
    Stack<Integer> minStack = new Stack<>();

    void push(int val) {
        stack.push(val);
        minStack.push(Math.min(val, minStack.isEmpty() ? val : minStack.peek()));
    }

    void pop() {
        stack.pop();
        minStack.pop();
    }

    int top() { return stack.peek(); }
    int getMin() { return minStack.peek(); }
}
```

## 5. Stack using Queues / Queue using Stacks
```java
// Queue using two stacks
class MyQueue {
    Stack<Integer> in = new Stack<>();
    Stack<Integer> out = new Stack<>();

    void push(int x) { in.push(x); }

    int pop() {
        if (out.isEmpty()) while (!in.isEmpty()) out.push(in.pop());
        return out.pop();
    }

    int peek() {
        if (out.isEmpty()) while (!in.isEmpty()) out.push(in.pop());
        return out.peek();
    }
}
```

## 6. Daily Temperatures (Monotonic Stack)
Use when: How many days until warmer
```java
int[] dailyTemperatures(int[] temperatures) {
    int[] result = new int[temperatures.length];
    Stack<Integer> stack = new Stack<>();
    for (int i = 0; i < temperatures.length; i++) {
        while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
            int prev = stack.pop();
            result[prev] = i - prev;
        }
        stack.push(i);
    }
    return result;
}
```

## 7. Largest Rectangle in Histogram
Use when: Find largest rectangle in histogram
```java
int largestRectangleArea(int[] heights) {
    Stack<Integer> stack = new Stack<>();
    int max = 0;
    int[] extended = new int[heights.length + 1];
    System.arraycopy(heights, 0, extended, 0, heights.length);
    for (int i = 0; i < extended.length; i++) {
        while (!stack.isEmpty() && extended[stack.peek()] > extended[i]) {
            int h = extended[stack.pop()];
            int w = stack.isEmpty() ? i : i - stack.peek() - 1;
            max = Math.max(max, h * w);
        }
        stack.push(i);
    }
    return max;
}
```