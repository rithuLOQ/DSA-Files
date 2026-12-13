package Leetcode;

import java.util.Arrays;

public class sumOfGCD {
//https://leetcode.com/problems/sum-of-gcd-of-formed-pairs/submissions/2069242236/?envType=daily-question&envId=2026-07-16
    public static long gcdSum(int[] nums) {
        int large=0;
        int[] prefixGCD = new int[nums.length];
        for (int i = 0; i < prefixGCD.length; i++) {
            if (nums[i]>large){
                large=nums[i];
            }
            prefixGCD[i] = gcd(nums[i], large);
        }
        Arrays.sort(prefixGCD);
        long count = 0;
        int start = 0;
        int end = prefixGCD.length-1;
        while (start < end){
            count += gcd(prefixGCD[start], prefixGCD[end]);
            start++;
            end--;
        }
        return count;
    }

    private static int gcd(int a, int b){
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        int[] nums = {};
        System.out.println(gcdSum(nums));
    }
}
