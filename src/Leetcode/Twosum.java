package Leetcode;

import java.util.Arrays;

public class Twosum {
        public static int[] twoSum(int[] nums, int target) {
            for (int i=0;i<nums.length;i++){
                for (int j=1;j<nums.length;j++){
                    if(i!=j){
                        if (nums[i]+nums[j]==target){
                            return new int[]{i,j};
                        }
                    }
                }
            }
            return new int[]{0,0};
        }
        //https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
        public static int[] twoSum1(int[] numbers, int target) {
            int left = 0;
            int right = numbers.length - 1;
            while (left < right){
                if (numbers[left] + numbers[right] == target){
                    return new int[]{left+1 , right+1};
                }
                if (numbers[left] + numbers[right] > target){
                    right--;
                }
                else {
                    left++;
                }
            }
            return new int[]{0,0};
        }

    public static void main(String[] args) {
        int[] arr={-10,-8,-2,1,2,5,6};
        int target=0;

        System.out.println(Arrays.toString(twoSum1(arr,target)));
        System.out.println(Arrays.toString(twoSum(arr,target)));
    }

}
