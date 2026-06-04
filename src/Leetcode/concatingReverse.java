package Leetcode;

import java.util.Arrays;

public class concatingReverse {
    public static int[] concatWithReverse(int[] nums) {
        int[] arr=new int[nums.length*2];
        int i=0;
        while(i<nums.length){
            arr[i]=nums[i];
            i++;
        }
        while (i<arr.length){
            arr[i]=nums[arr.length-i-1];
            i++;
        }
        return arr;
    }

    public static void main(String[] args) {
     int[] nums={1};
     nums=concatWithReverse(nums);
        System.out.println(Arrays.toString(nums));
    }
}
