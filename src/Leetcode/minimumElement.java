package Leetcode;

public class minimumElement {
    //https://leetcode.com/problems/minimum-element-after-replacement-with-digit-sum/?envType=problem-list-v2&envId=wivsagi1
    public static int minElement(int[] nums) {
        // Create a new array of the same size to store original numbers if needed later
        int[] arr = new int[nums.length];

        // Initialize minimum with the largest possible 32-bit integer value (Integer.MAX_VALUE)
        // This ensures any real digit sum calculated will be smaller than this initial value
        int minimum = 2147483647;

        // Loop through each element in the input 'nums' array
        for (int i = 0; i < nums.length; i++) {

            // 'temp' will store the running sum of the digits for the current number
            int temp = 0;

            // Create a copy of nums[i] so we can modify it inside the while loop
            // without destroying the original value (which we need for arr[i] later)
            int current = nums[i];

            // Loop to extract and sum digits until the number is completely broken down to 0
            while (current > 0) {
                // 1. 'current % 10' extracts the very last digit (e.g., 123 % 10 = 3)
                // 2. Add that extracted digit directly to our running sum 'temp'
                temp += current % 10;

                // 3. Integer division by 10 chops off the last digit we just processed
                // (e.g., 123 / 10 = 12). This prevents an infinite loop!
                current /= 10;
            }

            // If the digit sum of the current number is smaller than our global minimum,
            // update 'minimum' to hold this new lowest score
            if (temp < minimum) {
                minimum = temp;
            }

            // Copy the original untouched number from 'nums' into our new 'arr' array
            arr[i] = nums[i];
        }

        // Return the absolute smallest digit sum found across all numbers
        return minimum;
    }

    public static void main(String[] args) {
        int[] nums={999,19,199};
        System.out.println(minElement(nums));
    }
}
