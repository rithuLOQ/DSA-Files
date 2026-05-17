package BackTracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
//https://leetcode.com/problems/combination-sum-ii/submissions/2002854830/?envType=problem-list-v2&envId=backtracking
public class combinationUnique {
    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        // 1. Sort the array: Essential to handle duplicates and stop early (pruning) 📊
        Arrays.sort(candidates);

        // Start the recursive process
        backtrack(result, new ArrayList<>(), candidates, new boolean[candidates.length], target, 0);
        return result;
    }

    private static void backtrack(List<List<Integer>> result, List<Integer> tempList, int[] candidates, boolean[] used, int remain, int start) {
        // Base Case: If remain < 0, this path is a dead end 🛑
        if (remain < 0) {
            return;
        }
        // Base Case: If remain == 0, we found a valid combination! 🎉
        else if (remain == 0) {
            result.add(new ArrayList<>(tempList));
        }
        else {
            for (int i = start; i < candidates.length; i++) {
                // Skip if this specific index is already in our current path
                if (used[i]) continue;

                /*
                 * DUPLICATE HANDLING:
                 * If the current number is the same as the previous one, and the previous
                 * one was NOT used in this recursive step, it means we already explored
                 * all combinations starting with this value. Skip it to avoid duplicates! 🙅‍♂️
                 */
                if (i > 0 && candidates[i] == candidates[i - 1] && !used[i - 1]) continue;

                // 2. Action: Choose the number ✍️
                tempList.add(candidates[i]);
                used[i] = true;

                // 3. Explore: Move to the next index (i) since each element can only be used once
                // Note: We pass 'i' as the new 'start' to the next call
                backtrack(result, tempList, candidates, used, remain - candidates[i], i);

                // 4. Backtrack: Undo the choice to try other possibilities 🔄
                tempList.remove(tempList.size() - 1);
                used[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        int[] candidates = {10, 1, 2, 7, 6, 1, 5};
        int target = 8;

        // Output will show unique combinations that sum to 8
        System.out.println(combinationSum2(candidates, target));
    }
}