package Leetcode;

import java.util.Arrays;

public class movingZeros {
    //https://leetcode.com/problems/move-zeroes/description/?envType=problem-list-v2&envId=d515v6rd
    public static void moveZeroes(int[] nums) {
        // 1. Create a temporary array of the exact same size.
        // By default, Java initializes all elements in a new int array to 0!
        int[] newNums = new int[nums.length];

        int i = 0;      // Pointer to scan through the original 'nums' array
        int index = 0;  // Pointer to track where to place the next non-zero element in 'newNums'

        // 2. Loop through the entire original array
        while (i < nums.length) {
            // If the current element is NOT a zero...
            if (nums[i] != 0) {
                // Copy it over to our temporary array at the current 'index' position
                newNums[index] = nums[i];
                // Move the 'index' pointer forward to be ready for the next non-zero number
                index++;
            }
            // Always move 'i' forward to check the next number in the original array
            i++;
        }

        // Note: Any leftover positions in 'newNums' from 'index' to the end
        // remain 0 automatically because of Java's default array initialization! ✨

        // 3. Copy all elements from the temporary 'newNums' array back into
        // the original 'nums' array so the changes reflect outside this method.
        for (int j = 0; j < nums.length; j++) {
            nums[j] = newNums[j];
        }
    }

    public static void main(String[] args) {
        int[] nums={0,1,0,3,12};
        moveZeroes(nums);
        System.out.println(Arrays.toString(nums));
    }
}
