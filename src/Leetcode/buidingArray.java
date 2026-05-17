package Leetcode;

import java.util.Arrays;
//https://leetcode.com/problems/build-array-from-permutation/submissions/1933373597/
public class buidingArray {
    public static int[] buildArray(int[] nums) {
        int[] ans=new int[nums.length];
        for (int i = 0; i < ans.length; i++) {
            ans[i]=nums[nums[i]];
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums={0,2,1,5,3,4};
        System.out.println(Arrays.toString(buildArray(nums)));
    }
}
