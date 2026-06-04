package Recursion;
import java.util.Arrays;
public class bubbleSort {
    /**
     * Recursive Bubble Sort using the Inverted Triangle Pattern Method.
     *
     * Maps structural recursion to an array:
     * Row 'r' represents the current sorting boundary (unsorted array size).
     * Column 'c' represents the current index pointer performing the bubble-up comparisons.
     *
     * Visually mirrors this reducing space:
     * *** (r=3, c moves 0->1->2) -> Largest element bubbles to end
     * **  (r=2, c moves 0->1)    -> Next largest bubbles to end
     * *   (r=1, c moves 0)       -> Sorted!
     *
     * Time Complexity: O(n²) - Requires tracking roughly (n * n) / 2 recursive states.
     * Space Complexity: O(n) - Due to the recursive call stack frames. 📈
     *
     * Initial Call: sort(arr, arr.length - 1, 0);
     */
    static void sort(int arr[], int r, int c) {
        // BASE CASE 1: The row boundary has shrunk to 0.
        // This means all elements have been successfully bubbled up, and the array is fully sorted! 🎯
        if (r == 0) {
            return;
        }

        // INNER LOOP BEHAVIOR: As long as column 'c' is within the row 'r' boundary
        if (r > c) {
            // Core Bubble Sort Logic: Compare adjacent elements at index 'c' and 'c+1'
            if (arr[c] > arr[c + 1]) {
                // Swap if the current element is greater than the next element
                int temp = arr[c];
                arr[c] = arr[c + 1];
                arr[c + 1] = temp;
            }

            // Recursive Call: Act like 'c++' in a standard loop.
            // Move to the next index in the same row to continue bubbling the largest element forward.
            sort(arr, r, c + 1);
        }

        // OUTER LOOP BEHAVIOR: Triggered when 'c' reaches the end of the row boundary (c == r)
        else {
            // The largest element of this pass has successfully reached its final position at index 'r'.
            // We now decrement 'r' to shrink the unsorted zone (r - 1) and reset the column pointer to 0.
            sort(arr, r - 1, 0);
        }
    }

    public static void main(String[] args) {
        int[] arr={4,6,3,2,1};
        sort(arr,arr.length-1,0);
        System.out.println(Arrays.toString(arr));
    }
}
