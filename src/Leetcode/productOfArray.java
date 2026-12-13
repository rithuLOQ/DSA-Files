package Leetcode;

import java.util.Arrays;

public class productOfArray {
    public static int[] productExceptSelf(int[] nums) {
        int[] ans = new int[nums.length];
        int totalProduct = 1;
        int zeroCount = 0;

        // Step 1: Calculate total product of non-zero numbers and count zeros
        for (int num : nums) {
            if (num == 0) {
                zeroCount++;
            } else {
                totalProduct *= num;
            }
        }

        // Step 2: Fill output array using division logic
        for (int i = 0; i < nums.length; i++) {
            if (zeroCount > 1) {
                // More than 1 zero means every index product will end up being 0
                ans[i] = 0;
            } else if (zeroCount == 1) {
                // Exactly 1 zero: only the zero's position gets non-zero product
                if (nums[i] == 0) {
                    ans[i] = totalProduct;
                } else {
                    ans[i] = 0;
                }
            } else {
                // Standard case: No zeros present, safe to divide
                ans[i] = totalProduct / nums[i];
            }
        }

        return ans;
    }
    public static int[] productExceptSelf1(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        ans[0] = 1;
        for (int i = 1; i < n; i++) {
            ans[i] = ans[i - 1] * nums[i - 1];
        }

        int right = 1;
        for (int i = n - 1; i >= 0; i--) {
            ans[i] = ans[i] * right;
            right *= nums[i];
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] input = {1,2,3,4};
        input = productExceptSelf(input);
        System.out.println(Arrays.toString(input));
        // Output: [0, 0, 9, 0, 0] ✨
    }
}