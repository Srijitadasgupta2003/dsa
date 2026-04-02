package dp;

public class Knapsack {

    public static int knapsack(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[] dp = new int[capacity + 1];

        for (int i = 0; i < n; i++) {
            for (int w = capacity; w >= weights[i]; w--) {
                dp[w] = Math.max(dp[w], dp[w - weights[i]] + values[i]);
            }
        }
        return dp[capacity];
    }

    public static int knapsackWithItems(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                dp[i][w] = dp[i - 1][w];
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(dp[i][w],
                            dp[i - 1][w - weights[i - 1]] + values[i - 1]);
                }
            }
        }
        return dp[n][capacity];
    }

    public static void main(String[] args) {
        // Test 1: Classic example
        int[] weights1 = {2, 3, 4, 5};
        int[] values1 = {3, 4, 5, 6};
        int cap1 = 8;
        System.out.println("Test 1 (space-optimized): " + knapsack(weights1, values1, cap1) + " (expected 10)");
        System.out.println("Test 1 (2D table):        " + knapsackWithItems(weights1, values1, cap1) + " (expected 10)");

        // Test 2: Single item fits
        int[] weights2 = {10};
        int[] values2 = {100};
        int cap2 = 10;
        System.out.println("Test 2: " + knapsack(weights2, values2, cap2) + " (expected 100)");

        // Test 3: No item fits
        int[] weights3 = {5, 6, 7};
        int[] values3 = {10, 20, 30};
        int cap3 = 3;
        System.out.println("Test 3: " + knapsack(weights3, values3, cap3) + " (expected 0)");

        // Test 4: All items fit
        int[] weights4 = {1, 2, 3};
        int[] values4 = {10, 20, 30};
        int cap4 = 10;
        System.out.println("Test 4: " + knapsack(weights4, values4, cap4) + " (expected 60)");

        // Test 5: Larger example
        int[] weights5 = {10, 20, 30};
        int[] values5 = {60, 100, 120};
        int cap5 = 50;
        System.out.println("Test 5: " + knapsack(weights5, values5, cap5) + " (expected 220)");
    }
}
