package Arrays;

import java.util.Arrays;
//https://leetcode.com/problems/rotate-array/submissions/2073989143/
public class rotateAArray {
    public static void rotate(int[] nums, int k) {
        if (nums==null){
            return;
        }

        //If the k value is over nums.length or negative value. Modulus brings to right index
        k = k % nums.length;

        //Reverse the array entirely
        reverse(nums, 0, nums.length - 1);
        //Again reverse the 0 - k elements
        reverse(nums, 0, k - 1);
        //Again reverse the k - last element of the array and u will find the result
        reverse(nums, k, nums.length - 1);
    }

    public static void reverse(int[] nums, int start, int end){
        while (start < end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7};
        rotate(arr, 3);
        System.out.println(Arrays.toString(arr));
    }
}
