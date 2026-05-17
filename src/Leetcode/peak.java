package Leetcode;
//https://leetcode.com/problems/peak-index-in-a-mountain-array/submissions/1935300743/
public class peak {
    public static int peakIndexInMountainArray(int[] arr) {
        int start=0;
        int end=arr.length-1;
        while (start<=end){
            int mid=start+(end-start)/2;
            if (arr[mid]<arr[mid+1]){
                start=mid+1;
            }
            else if (arr[mid]>arr[mid+1]){
                end=mid;
                if (start==end){
                    return mid;
                }
            }
            else {
                return mid;
            }
        }
        return end;
    }

    public static void main(String[] args) {
        int[] arr={1,2,1,3,5,6,4};
        System.out.println(peakIndexInMountainArray(arr));
    }
}
