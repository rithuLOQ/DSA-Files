package Leetcode;

import java.util.Arrays;
//https://leetcode.com/problems/shuffle-the-array/submissions/1942465205/
public class shuffleArrays {
    public static int[] shuffle(int[] nums, int n) {
        int[] arr=new int[n*2];
        int count=0;
        int countPart2=0;
        for (int i=0;i<nums.length;i++){
            if (i%2==0){
                arr[i]=nums[count];
                count++;
            }
            else {
                arr[i]=nums[n+countPart2];
                countPart2++;
            }
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] nums={2,5,1,3,4,7};
        int n=3;
        System.out.println(Arrays.toString(shuffle(nums,n)));
    }
}
