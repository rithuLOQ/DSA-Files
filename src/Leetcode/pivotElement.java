package Leetcode;

import java.util.Arrays;
//https://leetcode.com/problems/partition-array-according-to-given-pivot/description/?envType=problem-list-v2&envId=array
public class pivotElement {
    public static int[] pivotArray(int[] nums, int pivot) {
        // 1. Create temporary arrays to separate the elements based on the pivot.
        // In the worst-case scenario, all elements could fall into a single category,
        // so we size each array to match 'nums.length'.
        int[] lesser = new int[nums.length];
        int lIndex = 0; // Tracks the current position in the 'lesser' array

        int[] greater = new int[nums.length];
        int gIndex = 0; // Tracks the current position in the 'greater' array

        int[] equalTo = new int[nums.length];
        int eIndex = 0; // Tracks the current position in the 'equalTo' array

        // 2. Classify each element from the original array into its respective group.
        // Because we iterate from left to right, the relative order of elements is preserved.
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < pivot) {
                lesser[lIndex] = nums[i];
                lIndex++;
            }
            else if (nums[i] > pivot) {
                greater[gIndex] = nums[i];
                gIndex++;
            }
            else { // This handles elements that are exactly equal to the pivot
                equalTo[eIndex] = nums[i];
                eIndex++;
            }
        }

        // 3. Reconstruct the original 'nums' array by merging the three groups back together.
        int count = 0; // Pointer to overwrite the original 'nums' array from the beginning

        // First, copy all elements smaller than the pivot
        for (int i = 0; i < lIndex; i++) {
            nums[count] = lesser[i];
            count++;
        }

        // Next, copy all elements equal to the pivot
        for (int i = 0; i < eIndex; i++) {
            nums[count] = equalTo[i];
            count++;
        }

        // Finally, copy all elements greater than the pivot
        for (int i = 0; i < gIndex; i++) {
            nums[count] = greater[i];
            count++;
        }

        // 4. Return the rearranged array
        return nums;
    }

    public static void main(String[] args) {
        int[] nums={9,12,5,10,14,3,10};
        int pivot=10;
        int[] ans=pivotArray(nums,pivot);
        System.out.print(Arrays.toString(ans));
    }
}
