package BackTracking;
import java.util.*;
//https://leetcode.com/problems/combinations/?envType=problem-list-v2&envId=backtracking
public class combineProblm {

    /**
     * Entry point: Initializes the result list and starts the recursive process.
     */
    public static List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        // We start with an empty tempList and begin looking at numbers starting from 1.
        List<Integer> current = new ArrayList<>();
        backtrack(result, current, n, k, 1);

        return result;
    }

    /**
     * The recursive helper function that explores all combinations.
     * @param result   - The master list storing all found combinations.
     * @param tempList - Our "working" list (current combination being built).
     * @param n        - The max range (1 to n).
     * @param k        - The required size of each combination.
     * @param j        - The starting number for the current loop to avoid duplicates.
     */
    private static void backtrack(List<List<Integer>> result, List<Integer> tempList, int n, int k, int j) {

        // 1. BASE CASE / STOP CONDITION
        // If our current list has exactly 'k' numbers, we found a valid combination!
        if (tempList.size() == k) {
            /*
             * IMPORTANT: We add 'new ArrayList<>(tempList)' instead of just 'tempList'.
             * Why? Because 'tempList' is a reference that gets modified constantly.
             * If we add the reference, all our results would end up empty after backtracking.
             * We are taking a "snapshot" of the list as it looks right now.
             */
            result.add(new ArrayList<>(tempList));
            return; // We reached the depth k, no need to go deeper.
        }

        // 2. THE RECURSIVE LOOP
        // We start 'i' from 'j' to ensure we only move forward.
        // This naturally prevents picking [2, 1] if we already have [1, 2].
        for (int i = j; i <= n; i++) {

            // STEP A: Choose
            // Add the current number 'i' to our combination.
            tempList.add(i);

            // STEP B: Explore
            // Call the function again, but start from 'i + 1' for the next number.
            // This ensures we don't pick the same number twice in one list.
            backtrack(result, tempList, n, k, i + 1);

            // STEP C: Backtrack (The "Undo" Button)
            // Once the recursive call finishes, we remove the last element.
            // This clears the spot so the loop can try the NEXT value of 'i'.
            tempList.remove(tempList.size() - 1);
        }
    }

    public static void main(String[] args) {
        // Example: From {1, 2, 3, 4}, pick sets of 2.
        System.out.println(combine(4, 2));
    }
}