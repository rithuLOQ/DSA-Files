package Leetcode;

import java.util.Arrays;

public class mergingArrays {
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        if (m+n!=nums1.length){
            return;
        }
        int[] nums=new int[nums1.length];
        int i=0;
        int first=0;
        int second=0;
        while (first<m && second<n){
            if (nums1[first]<nums2[second]){
                nums[i]=nums1[first];
                first++;
                i++;
            }
            else {
                nums[i]=nums2[second];
                second++;
                i++;
            }
        }
        while (first<m){
            nums[i]=nums1[first];
            first++;
            i++;
        }
        while (second<n){
            nums[i]=nums2[second];
            second++;
            i++;
        }

        for (int k = 0; k < nums1.length; k++) {
            nums1[k] = nums[k];
        }
    }

    public static void main(String[] args) {
        int[] nums1={1,2,3,0,0,0};
        int[] nums2={2,5,6};
        merge(nums1,3,nums2,3);
        System.out.println(Arrays.toString(nums1));
    }
}
