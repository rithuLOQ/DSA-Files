package Leetcode.BinarySearch;
//https://leetcode.com/problems/search-in-rotated-sorted-array/submissions/2004329373/
public class searchInRotatedArray {
    public static int search(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            // 💡 Calculate mid using this way to prevent integer overflow for very large arrays
            int mid = start + (end - start) / 2;

            // ✅ Base Case: If we found the target, return the index immediately
            if (nums[mid] == target) {
                return mid;
            }

            /**
             * 🚩 THE ROTATION LOGIC:
             * In a rotated array, at least one half (left or right) MUST be sorted.
             * We find which side is sorted first, then check if our target sits in that range.
             */

            // 1️⃣ Check if the LEFT side is sorted
            if (nums[start] <= nums[mid]) {
                // If target is between the start and mid, it's definitely in this sorted left half
                if (target >= nums[start] && target < nums[mid]) {
                    end = mid - 1; // Narrow search to the left
                } else {
                    // Otherwise, the target must be in the right half (even if it's unsorted/rotated)
                    start = mid + 1;
                }
            }

            // 2️⃣ If the left side isn't sorted, the RIGHT side MUST be sorted
            else {
                // Check if the target is between mid and the end
                if (target > nums[mid] && target <= nums[end]) {
                    start = mid + 1; // Narrow search to the right
                } else {
                    // Otherwise, the target must be in the left half
                    end = mid - 1;
                }
            }
        }

        // ❌ If the loop finishes without finding the target
        return -1;
    }

    public static void main(String[] args) {
        // Test case 1: Standard rotated array
        int[] nums1 = {4, 5, 6, 7, 8, 1, 2, 3};
        int target1 = 8;
        System.out.println("Result 1: " + search(nums1, target1)); // Output: 4

        // Test case 2: Small rotated array (The edge case we hit earlier!)
        int[] nums2 = {3, 1};
        int target2 = 1;
        System.out.println("Result 2: " + search(nums2, target2)); // Output: 1
    }
}