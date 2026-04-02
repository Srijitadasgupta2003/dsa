package arrays;

public class BinarySearch {

    public static int binarySearch(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static int lowerBound(int[] nums, int target) {
        int left = 0;
        int right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    public static int upperBound(int[] nums, int target) {
        int left = 0;
        int right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 7, 9, 11, 13, 15};

        // Test 1: Find existing element
        System.out.println("Test 1: " + binarySearch(nums, 7) + " (expected 3)");

        // Test 2: Element not found
        System.out.println("Test 2: " + binarySearch(nums, 6) + " (expected -1)");

        // Test 3: First element
        System.out.println("Test 3: " + binarySearch(nums, 1) + " (expected 0)");

        // Test 4: Last element
        System.out.println("Test 4: " + binarySearch(nums, 15) + " (expected 7)");

        // Test 5: Lower bound
        int[] dupes = {1, 2, 2, 2, 3, 4, 5};
        System.out.println("Test 5: " + lowerBound(dupes, 2) + " (expected 1)");

        // Test 6: Upper bound
        System.out.println("Test 6: " + upperBound(dupes, 2) + " (expected 4)");
    }
}
