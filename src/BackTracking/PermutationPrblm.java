package BackTracking;

import java.util.ArrayList;
import java.util.List;

/**
 * PROBLEM: Permutations (LeetCode 46)
 * GOAL: Given an array of distinct integers, return all possible permutations.
 * TECHNIQUE: Backtracking (State-Space Search)
 */
public class PermutationPrblm {

    /**
     * Entry point method to initialize the result and start recursion.
     */
    public static List<List<Integer>> permute(int[] candidates) {
        // 1. Initialize the final list of lists that will store all permutations.
        List<List<Integer>> result = new ArrayList<>();

        // 2. Start the recursive backtracking process.
        // We pass: result list, the input array, and a fresh temporary list for the first path.
        Backtrack(result, candidates, new ArrayList<>());

        return result;
    }

    /**
     * The Recursive Engine
     * @param result   Global storage for all valid permutations found.
     * @param candidates The original input array (pool of numbers to pick from).
     * @param tempList The 'current path' or working permutation we are building.
     */
    private static void Backtrack(List<List<Integer>> result, int[] candidates, List<Integer> tempList) {

        // --- BASE CASE ---
        // If the current path's size equals the input array length, we've used every number once.
        if (tempList.size() == candidates.length) {
            /*
             * CRITICAL STEP: Why 'new ArrayList<>(tempList)'?
             * In Java, objects are passed by reference. If we just add 'tempList',
             * every entry in 'result' would point to the SAME list, which eventually
             * becomes empty after all backtracking is done.
             * We must create a "Deep Copy" (snapshot) of the current state. 📸
             */
            result.add(new ArrayList<>(tempList));
            return; // Stop this branch and go back (backtrack)
        }

        // --- RECURSIVE STEP (The "For" Loop) ---
        // At every level of the tree, we try to pick every possible number from the candidates.
        for (int j = 0; j < candidates.length; j++) {

            // 1. CONSTRAINT CHECK (Pruning)
            // Since permutations don't allow duplicate elements in a single path,
            // we skip the current candidate if it's already in our working list.
            if (tempList.contains(candidates[j])) {
                continue;
            }

            // 2. CHOOSE 🎯
            // Add the current candidate to our "path" and move forward.
            tempList.add(candidates[j]);

            // 3. EXPLORE (Recurse) 🔍
            // Move to the next level of the tree to pick the NEXT number.
            Backtrack(result, candidates, tempList);

            // 4. UN-CHOOSE (Backtrack) 🔙
            // This is the magic! Once the recursion above finishes, we remove the last
            // element we added. This "cleans up" the list so that the loop can try
            // a different number for this same position in the next iteration.
            tempList.remove(tempList.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3};

        /*
         * EXPECTED OUTPUT:
         * [[1, 2, 3], [1, 3, 2], [2, 1, 3], [2, 3, 1], [3, 1, 2], [3, 2, 1]]
         */
        System.out.println("All Permutations: " + permute(arr));
    }
}