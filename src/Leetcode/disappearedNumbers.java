package Leetcode;

import LinkedList.Questions.InterviewQns;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class disappearedNumbers {

    public static List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> disappeared = new ArrayList<>();

        // ==========================================
        // STEP 1: CYCLIC SORT (Place numbers in their homes) 🔄
        // ==========================================
        int i = 0;
        while (i < nums.length) {
            // Since numbers are in the range [1, n], the correct index for any value
            // is always (value - 1). For example, the number 4 belongs at index 3.
            int correct = nums[i] - 1;

            // Check if the current number is already sitting at its correct home index.
            // If it isn't, swap it to where it belongs!
            if (nums[i] != nums[correct]) {
                // Standard swap to place nums[i] at its correct target index
                int temp = nums[correct];
                nums[correct] = nums[i];
                nums[i] = temp;

                // ⚠️ CRITICAL TRICK: We DO NOT increment 'i' here!
                // Swapping brings a brand new, unexamined number to index 'i'.
                // We must keep 'i' right here so the loop evaluates this new number next.
            } else {
                // If the number is already in its correct spot, or if it is a
                // duplicate of a number already in that spot, safely move forward.
                i++;
            }
        }

        // ==========================================
        // STEP 2: SCAN & REVEAL THE MISSING NUMBERS 🔍
        // ==========================================
        // Now that the array is as sorted as possible, any index 'j' that doesn't
        // contain the value (j + 1) means that the number (j + 1) is missing!
        for (int j = 0; j < nums.length; j++) {
            if (j + 1 != nums[j]) {
                disappeared.add(j + 1); // Found a missing number! 🎯
            }
        }

        return disappeared;
    }

    public static void main(String[] args) {
        int[] nums={1,1};
        List<Integer> disappered=findDisappearedNumbers(nums);
        System.out.println(Arrays.toString(nums));
        System.out.println(disappered);
    }
}
