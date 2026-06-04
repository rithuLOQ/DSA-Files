package Leetcode;
//https://leetcode.com/problems/median-of-two-sorted-arrays/submissions/2016392474/?envType=problem-list-v2&envId=d515v6rd
public class medianOfArray {
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // 1. Create a new merged array to hold all elements from both arrays 📑
        int[] arr = new int[nums2.length + nums1.length];

        // Pointers for nums1, nums2, and the new merged array respectively
        int n1 = 0;
        int n2 = 0;
        int i = 0;

        // 2. Merge elements from both arrays in sorted order 🧭
        // This loop runs as long as BOTH arrays still have elements left to compare
        while (n1 < nums1.length && n2 < nums2.length && i < arr.length) {
            if (nums1[n1] < nums2[n2]) {
                arr[i] = nums1[n1]; // Take the smaller element from nums1
                n1++;               // Move nums1 pointer forward
            } else {
                arr[i] = nums2[n2]; // Take the smaller element from nums2
                n2++;               // Move nums2 pointer forward
            }
            i++;                    // Move merged array pointer forward
        }

        // 3. Clean up remaining elements 🧹
        // If nums1 still has elements left, copy them over
        while (n1 < nums1.length && i < arr.length) {
            arr[i] = nums1[n1];
            n1++;
            i++;
        }

        // If nums2 still has elements left, copy them over
        while (n2 < nums2.length && i < arr.length) {
            arr[i] = nums2[n2];
            n2++;
            i++;
        }

        // 4. Calculate and return the median 🎯
        // Case A: If the total length is odd, return the exact middle element
        if (arr.length % 2 != 0) {
            return (double) arr[arr.length / 2];
        }

        // Case B: If the total length is even, return the average of the two middle elements
        return (double) (arr[arr.length / 2] + arr[(arr.length / 2) - 1]) / 2;
    }

    public static void main(String[] args) {
        int[] num1={1,3};
        int[] num2={2};
        System.out.println(findMedianSortedArrays(num1,num2));
    }
}
