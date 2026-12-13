package Recursion;

public class binarySearchRec {
    /**
     * Searches for a target value in a rotated sorted array using recursion.
     *
     * @param arr    The rotated sorted array.
     * @param target The value to search for.
     * @param start  The starting index of the current search range.
     * @param end    The ending index of the current search range.
     * @return       The index of the target if found; otherwise, -1.
     */
    static int rotatedBinarySearch(int[] arr, int target, int start, int end) {
        // Base case: search range is exhausted, target is not in the array
        if (start > end) {
            return -1;
        }

        // Calculate middle index safely to prevent integer overflow
        int mid = start + (end - start) / 2;

        // Target found at the middle index
        if (arr[mid] == target) {
            return mid;
        }

        // Case 1: The left half (from start to mid) is sorted
        if (arr[start] <= arr[mid]) {
            // Check if the target lies within this sorted left half
            if (target <= arr[mid] && target >= arr[start]) {
                return rotatedBinarySearch(arr, target, start, mid - 1); // Search left
            } else {
                return rotatedBinarySearch(arr, target, mid + 1, end);   // Search right
            }
        }

        // Case 2: The right half (from mid to end) must be sorted
        // Check if the target lies within this sorted right half
        if (arr[end] >= target && arr[mid] < target) {
            return rotatedBinarySearch(arr, target, mid + 1, end);       // Search right
        } else {
            return rotatedBinarySearch(arr, target, start, mid - 1);     // Search left
        }
    }

    public static void main(String[] args) {
        int[] arr={5,6,7,8,9,1,2,3};
        System.out.println(rotatedBinarySearch(arr,9,0,arr.length-1));
    }

}
