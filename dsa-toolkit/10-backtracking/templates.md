# Backtracking Templates

## Generic Backtracking Framework
```java
void backtrack(List<List<Integer>> result, List<Integer> current, int[] nums, boolean[] used) {
    // Base case: solution found
    if (isSolution(current)) {
        result.add(new ArrayList<>(current)); // COPY the list!
        return;
    }
    // Try all candidates
    for (int i = 0; i < nums.length; i++) {
        if (used[i]) continue; // skip used
        if (i > 0 && nums[i] == nums[i-1] && !used[i-1]) continue; // skip duplicates

        current.add(nums[i]); // choose
        used[i] = true;
        backtrack(result, current, nums, used); // explore
        current.remove(current.size() - 1); // unchoose
        used[i] = false;
    }
}
```

## 1. Subsets
Use when: Generate all subsets / power set
```java
List<List<Integer>> subsets(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    Arrays.sort(nums); // for duplicate handling
    backtrack(result, new ArrayList<>(), nums, 0);
    return result;
}

void backtrack(List<List<Integer>> result, List<Integer> current, int[] nums, int start) {
    result.add(new ArrayList<>(current)); // add every state
    for (int i = start; i < nums.length; i++) {
        current.add(nums[i]);
        backtrack(result, current, nums, i + 1);
        current.remove(current.size() - 1);
    }
}
```

## 2. Subsets II (with duplicates)
```java
List<List<Integer>> subsetsWithDup(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    Arrays.sort(nums);
    backtrack(result, new ArrayList<>(), nums, 0);
    return result;
}

void backtrack(List<List<Integer>> result, List<Integer> current, int[] nums, int start) {
    result.add(new ArrayList<>(current));
    for (int i = start; i < nums.length; i++) {
        if (i > start && nums[i] == nums[i-1]) continue; // skip duplicates at same level
        current.add(nums[i]);
        backtrack(result, current, nums, i + 1);
        current.remove(current.size() - 1);
    }
}
```

## 3. Permutations
Use when: Generate all permutations
```java
List<List<Integer>> permute(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    boolean[] used = new boolean[nums.length];
    Arrays.sort(nums);
    backtrack(result, new ArrayList<>(), nums, used);
    return result;
}

void backtrack(List<List<Integer>> result, List<Integer> current, int[] nums, boolean[] used) {
    if (current.size() == nums.length) {
        result.add(new ArrayList<>(current));
        return;
    }
    for (int i = 0; i < nums.length; i++) {
        if (used[i]) continue;
        if (i > 0 && nums[i] == nums[i-1] && !used[i-1]) continue; // skip duplicates
        used[i] = true;
        current.add(nums[i]);
        backtrack(result, current, nums, used);
        current.remove(current.size() - 1);
        used[i] = false;
    }
}
```

## 4. Combination Sum (unlimited use)
Use when: Find combinations that sum to target, can reuse elements
```java
List<List<Integer>> combinationSum(int[] candidates, int target) {
    List<List<Integer>> result = new ArrayList<>();
    Arrays.sort(candidates);
    backtrack(result, new ArrayList<>(), candidates, target, 0);
    return result;
}

void backtrack(List<List<Integer>> result, List<Integer> current, int[] candidates, int remain, int start) {
    if (remain == 0) {
        result.add(new ArrayList<>(current));
        return;
    }
    for (int i = start; i < candidates.length; i++) {
        if (candidates[i] > remain) break; // pruning
        current.add(candidates[i]);
        backtrack(result, current, candidates, remain - candidates[i], i); // i (not i+1) for reuse
        current.remove(current.size() - 1);
    }
}
```

## 5. Combination Sum II (each element once)
```java
void backtrack(List<List<Integer>> result, List<Integer> current, int[] candidates, int remain, int start) {
    if (remain == 0) {
        result.add(new ArrayList<>(current));
        return;
    }
    for (int i = start; i < candidates.length; i++) {
        if (candidates[i] > remain) break;
        if (i > start && candidates[i] == candidates[i-1]) continue; // skip duplicates
        current.add(candidates[i]);
        backtrack(result, current, candidates, remain - candidates[i], i + 1); // i+1 for no reuse
        current.remove(current.size() - 1);
    }
}
```

## 6. N-Queens
Use when: Place n queens on n×n board with no conflicts
```java
List<List<String>> solveNQueens(int n) {
    List<List<String>> result = new ArrayList<>();
    char[][] board = new char[n][n];
    for (char[] row : board) Arrays.fill(row, '.');
    boolean[] cols = new boolean[n];
    boolean[] diag1 = new boolean[2 * n]; // row - col + n
    boolean[] diag2 = new boolean[2 * n]; // row + col
    backtrack(result, board, 0, cols, diag1, diag2);
    return result;
}

void backtrack(List<List<String>> result, char[][] board, int row, boolean[] cols, boolean[] diag1, boolean[] diag2) {
    int n = board.length;
    if (row == n) {
        List<String> solution = new ArrayList<>();
        for (char[] r : board) solution.add(new String(r));
        result.add(solution);
        return;
    }
    for (int col = 0; col < n; col++) {
        if (cols[col] || diag1[row - col + n] || diag2[row + col]) continue;
        board[row][col] = 'Q';
        cols[col] = diag1[row - col + n] = diag2[row + col] = true;
        backtrack(result, board, row + 1, cols, diag1, diag2);
        board[row][col] = '.';
        cols[col] = diag1[row - col + n] = diag2[row + col] = false;
    }
}
```

## 7. Word Search (Grid Backtracking)
Use when: Find word in grid
```java
boolean exist(char[][] board, String word) {
    for (int i = 0; i < board.length; i++) {
        for (int j = 0; j < board[0].length; j++) {
            if (backtrack(board, word, i, j, 0)) return true;
        }
    }
    return false;
}

boolean backtrack(char[][] board, String word, int i, int j, int idx) {
    if (idx == word.length()) return true;
    if (i < 0 || i >= board.length || j < 0 || j >= board[0].length || board[i][j] != word.charAt(idx)) return false;
    char temp = board[i][j];
    board[i][j] = '#'; // mark visited
    boolean found = backtrack(board, word, i+1, j, idx+1) ||
                    backtrack(board, word, i-1, j, idx+1) ||
                    backtrack(board, word, i, j+1, idx+1) ||
                    backtrack(board, word, i, j-1, idx+1);
    board[i][j] = temp; // restore
    return found;
}
```

## 8. Generate Parentheses
```java
List<String> generateParenthesis(int n) {
    List<String> result = new ArrayList<>();
    backtrack(result, new StringBuilder(), 0, 0, n);
    return result;
}

void backtrack(List<String> result, StringBuilder current, int open, int close, int max) {
    if (current.length() == 2 * max) {
        result.add(current.toString());
        return;
    }
    if (open < max) {
        current.append('(');
        backtrack(result, current, open + 1, close, max);
        current.deleteCharAt(current.length() - 1);
    }
    if (close < open) {
        current.append(')');
        backtrack(result, current, open, close + 1, max);
        current.deleteCharAt(current.length() - 1);
    }
}
```

## 9. Palindrome Partitioning
```java
List<List<String>> partition(String s) {
    List<List<String>> result = new ArrayList<>();
    backtrack(result, new ArrayList<>(), s, 0);
    return result;
}

void backtrack(List<List<String>> result, List<String> current, String s, int start) {
    if (start == s.length()) {
        result.add(new ArrayList<>(current));
        return;
    }
    for (int end = start + 1; end <= s.length(); end++) {
        String sub = s.substring(start, end);
        if (isPalindrome(sub)) {
            current.add(sub);
            backtrack(result, current, s, end);
            current.remove(current.size() - 1);
        }
    }
}

boolean isPalindrome(String s) {
    int l = 0, r = s.length() - 1;
    while (l < r) if (s.charAt(l++) != s.charAt(r--)) return false;
    return true;
}
```
