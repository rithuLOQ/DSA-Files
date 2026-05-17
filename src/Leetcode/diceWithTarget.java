package Leetcode;

import java.util.ArrayList;

public class diceWithTarget {
    // Method to find and print all possible dice combinations that sum up to a specific target 🎯
    public static void numRollsToTarget(String processed, int target) {

        // Base case: If our remaining target hits exactly 0, it means our current path of rolls adds up perfectly! 🎉
        if (target==0){
            // Print the successful sequence of dice rolls stored in the 'processed' string 🖨️
            System.out.println(processed);
            // Stop this specific recursive branch and return to the previous step 🛑
            return;
        }

        // Loop through the possible faces of a standard die (1 through 6) 🎲
        // The condition 'i <= target' is a smart optimization: it stops us from rolling a number bigger than the remaining target, preventing negative targets 🛡️
        for (int i = 1; i <= 6 && i<=target; i++) {

            // The Recursive Step 🔄:
            // 1. Add the current roll 'i' to our 'processed' string path ➕
            // 2. Subtract the rolled amount 'i' from our 'target' to see how much is left ➖
            numRollsToTarget(processed+i, target-i);
        }
    }
    public static ArrayList<String> numRollsToTargetArray(String processed, int target) {
        ArrayList<String> result=new ArrayList<>();
        if (target==0){
            result.add(processed);
            return result;
        }
        for (int i = 1; i <= 6 && i<=target; i++) {
            result.addAll(numRollsToTargetArray(processed+i, target-i));
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println(numRollsToTargetArray("", 4));
    }
}
