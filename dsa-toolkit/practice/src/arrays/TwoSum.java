package arrays;

import java.util.HashMap;
import java.util.Arrays;

public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        // Test 1: Basic case
        int[] result1 = twoSum(new int[]{2, 7, 11, 15}, 9);
        System.out.println("Test 1: " + Arrays.toString(result1) + " (expected [0, 1])");

        // Test 2: Non-adjacent elements
        int[] result2 = twoSum(new int[]{3, 2, 4}, 6);
        System.out.println("Test 2: " + Arrays.toString(result2) + " (expected [1, 2])");

        // Test 3: Duplicate values
        int[] result3 = twoSum(new int[]{3, 3}, 6);
        System.out.println("Test 3: " + Arrays.toString(result3) + " (expected [0, 1])");

        // Test 4: Negative numbers (-1 + 2 = 1)
        int[] result4 = twoSum(new int[]{-1, 0, 1, 2}, 1);
        System.out.println("Test 4: " + Arrays.toString(result4) + " (expected [0, 3] or [1, 2])");
    }
}
