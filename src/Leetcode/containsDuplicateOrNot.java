package Leetcode;

public class containsDuplicateOrNot {
    public static int containsDuplicate(int[] nums) {
        int xorResult = 0;

        // 1. XOR all elements in the array
        for (int num : nums) {
            xorResult ^= num;
        }

        // 2. XOR with all numbers from 1 to n-1
        for (int i = 1; i < nums.length; i++) {
            xorResult ^= i;
        }

        // The remaining value is the duplicate
        return xorResult;
    }

    public static void main(String[] args) {
        int[] arr={1,2,3,1};
        System.out.println(containsDuplicate(arr));
    }
}
