package Leetcode;
//https://leetcode.com/problems/smallest-missing-multiple-of-k/submissions/2119082626/?envType=daily-question&envId=2026-08-25
public class smallestMultipleTwo {
    public static int missingMultiple(int[] nums, int k) {
        if (nums == null || k == 0){
            return 0;
        }

        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max){
                max = nums[i];
            }
        }

        int i = 1;
        while (k * i < max){
            boolean is_present = false;
            for (int j = 0; j < nums.length; j++) {
                if (k*i == nums[j]){
                    is_present = true;
                }
            }
            if (!is_present){
                return k*i;
            }
            i++;
        }
        int rem = max % k;
        int ans = (Math.abs(rem - k)) + max;
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(missingMultiple(new int[]{8,2,3,4,6}, 2));
    }
}
