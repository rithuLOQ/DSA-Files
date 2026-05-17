package BackTracking;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
//https://leetcode.com/problems/permutations-ii/submissions/2002060648/?envType=problem-list-v2&envId=backtracking
public class permutationUnique {
    public static List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        // 1. Sort the array! This is key for handling duplicates easily 🗂️
        Arrays.sort(nums);

        // 2. Use a boolean array to track which index we've already picked 🚩
        backtrack(result, new ArrayList<>(), nums, new boolean[nums.length]);

        return result;
    }

    private static void backtrack(List<List<Integer>> result, List<Integer> tempList, int[] nums, boolean[] used) {
        // --- BASE CASE ---
        if (tempList.size() == nums.length) {
            result.add(new ArrayList<>(tempList)); // Take that snapshot! 📸
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            // --- CONSTRAINT CHECKS (Pruning) ---

            // Skip if this specific index is already used ❌
            if (used[i]) continue;

            // Skip if the current number is the same as the previous one
            // AND the previous one hasn't been used in this path yet.
            // This prevents generating the same permutation twice! 🛑
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;

            // --- CHOOSE ---
            used[i] = true;
            tempList.add(nums[i]);

            // --- EXPLORE ---
            backtrack(result, tempList, nums, used);

            // --- UN-CHOOSE ---
            used[i] = false;
            tempList.remove(tempList.size() - 1);
        }
    }
    public static void main(String[] args) {
        int[] arr = {1,1,2};
        System.out.println("All Permutations: " + permuteUnique(arr));
    }
}
