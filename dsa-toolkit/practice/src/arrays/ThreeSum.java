package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {

    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Test 1: Multiple triplets
        List<List<Integer>> result1 = threeSum(new int[]{-1, 0, 1, 2, -1, -4});
        System.out.println("Test 1: " + result1 + " (expected [[-1,-1,2],[-1,0,1]])");

        // Test 2: No valid triplets
        List<List<Integer>> result2 = threeSum(new int[]{0, 1, 1});
        System.out.println("Test 2: " + result2 + " (expected [])");

        // Test 3: All zeros
        List<List<Integer>> result3 = threeSum(new int[]{0, 0, 0});
        System.out.println("Test 3: " + result3 + " (expected [[0,0,0]])");

        // Test 4: No solution
        List<List<Integer>> result4 = threeSum(new int[]{1, 2, 3, 4, 5});
        System.out.println("Test 4: " + result4 + " (expected [])");
    }
}
