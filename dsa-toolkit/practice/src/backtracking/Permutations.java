package backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Permutations {

    public static List<List<Integer>> permutations(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backtrack(nums, used, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] nums, boolean[] used, List<Integer> current, List<List<Integer>> result) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            used[i] = true;
            current.add(nums[i]);
            backtrack(nums, used, current, result);
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    public static List<List<Integer>> permutationsSwap(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrackSwap(nums, 0, result);
        return result;
    }

    private static void backtrackSwap(int[] nums, int start, List<List<Integer>> result) {
        if (start == nums.length) {
            List<Integer> perm = new ArrayList<>();
            for (int num : nums) perm.add(num);
            result.add(perm);
            return;
        }
        for (int i = start; i < nums.length; i++) {
            int temp = nums[start];
            nums[start] = nums[i];
            nums[i] = temp;

            backtrackSwap(nums, start + 1, result);

            nums[i] = nums[start];
            nums[start] = temp;
        }
    }

    public static void main(String[] args) {
        // Test 1: Three elements
        List<List<Integer>> result1 = permutations(new int[]{1, 2, 3});
        System.out.println("Test 1 (used array):");
        for (List<Integer> p : result1) System.out.println("  " + p);
        System.out.println("  Count: " + result1.size() + " (expected 6)");

        System.out.println();

        // Test 2: Swap-based
        List<List<Integer>> result2 = permutationsSwap(new int[]{1, 2, 3});
        System.out.println("Test 2 (swap-based):");
        for (List<Integer> p : result2) System.out.println("  " + p);
        System.out.println("  Count: " + result2.size() + " (expected 6)");

        // Test 3: Single element
        List<List<Integer>> result3 = permutations(new int[]{42});
        System.out.println("Test 3 (single): " + result3 + " (expected [[42]])");

        // Test 4: Two elements
        List<List<Integer>> result4 = permutations(new int[]{1, 2});
        System.out.println("Test 4 (two): " + result4 + " (expected [[1,2], [2,1]])");
    }
}
