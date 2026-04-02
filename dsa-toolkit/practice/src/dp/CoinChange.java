package dp;

import java.util.Arrays;

public class CoinChange {

    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static int coinChangeWays(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        dp[0] = 1;

        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) {
                dp[i] += dp[i - coin];
            }
        }
        return dp[amount];
    }

    public static void main(String[] args) {
        // Test 1: Minimum coins
        System.out.println("Min coins (1,2,5), amount 11: " + coinChange(new int[]{1, 2, 5}, 11) + " (expected 3)");
        System.out.println("Min coins (2), amount 3:     " + coinChange(new int[]{2}, 3) + " (expected -1)");
        System.out.println("Min coins (1), amount 0:     " + coinChange(new int[]{1}, 0) + " (expected 0)");
        System.out.println("Min coins (1,5,10,25), 30:   " + coinChange(new int[]{1, 5, 10, 25}, 30) + " (expected 2)");

        System.out.println();

        // Test 2: Number of ways
        System.out.println("Ways (1,2,5), amount 5:  " + coinChangeWays(new int[]{1, 2, 5}, 5) + " (expected 4)");
        System.out.println("Ways (2), amount 3:      " + coinChangeWays(new int[]{2}, 3) + " (expected 0)");
        System.out.println("Ways (1,2,3), amount 4:  " + coinChangeWays(new int[]{1, 2, 3}, 4) + " (expected 4)");
    }
}
