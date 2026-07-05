package PrefixSum;

class NumArray {
    // This array stores our "Prefix Sums" (running totals).
    // In this array, 'this.nums[i]' means: "The sum of all numbers from index 0 up to index i".
    private int[] nums;

    /**
     * CONSTRUCTOR: Pre-calculates the running totals.
     * Time Complexity: O(N) - Loops through the array once.
     */
    public NumArray(int[] nums) {
        // Create our prefix array with the EXACT same size as the original array.
        // No confusing +1 size shifts here!
        this.nums = new int[nums.length];

        // Base Case: The sum up to index 0 is just the first number itself.
        this.nums[0] = nums[0];

        // Loop through the rest of the array starting from index 1.
        for (int i = 1; i < nums.length; i++) {
            // To get the total sum up to the current index 'i', we take:
            // (The total sum we calculated up to the previous index) + (The new number at index 'i')
            this.nums[i] = this.nums[i - 1] + nums[i];
        }
    }

    /**
     * SUM RANGE FUNCTION: Answers the query instantly in O(1) time!
     * * Concept: To get the sum between 'left' and 'right', we take the total sum
     * up to 'right' and subtract the total sum of everything BEFORE 'left'.
     */
    public int sumRange(int left, int right) {
        // EDGE CASE: If 'left == 0', it means we want the sum from the very beginning.
        // We don't need to subtract anything! We can just return the pre-calculated sum at 'right'.
        // This also saves us from a 'this.nums[-1]' error! 🛡️
        if (left == 0) {
            return this.nums[right];
        }

        // NORMAL CASE: If 'left' is greater than 0, we take the sum up to 'right'
        // and chop off the unwanted prefix sum that comes right before 'left' (which is at 'left - 1').
        return this.nums[right] - this.nums[left - 1];
    }
    public static void main(String[] args) {
        NumArray num=new NumArray(new int[]{-2, 0, 3, -5, 2, -1});

        System.out.println(num.sumRange(0,2));
    }
}
