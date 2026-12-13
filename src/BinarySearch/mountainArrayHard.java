package BinarySearch;
//https://leetcode.com/problems/find-in-mountain-array/submissions/2056877624/
public class mountainArrayHard {
    private static int AscSearch(int[] arr, int start, int end, int target){
        while(start<=end){
            int mid=start+(end-start)/2;
            if (arr[mid]<target){
                start=mid+1;
            } else if (arr[mid]>target) {
                end=mid-1;
            }
            else {
                return mid;
            }
        }
        return -1;
    }

    private static int DesSearch(int[] arr, int start, int end, int target){
        while (start<=end){
            int mid=start+(end-start)/2;
            if (arr[mid]>target){
                start=mid+1;
            } else if (arr[mid]<target) {
                end=mid-1;
            }
            else {
                return mid;
            }
        }
        return -1;
    }

    private static int peakElement(int[] arr){
        int start=0;
        int end=arr.length-1;
        while (start<end){
            int mid = start+(end-start)/2;
            if (arr[mid]>arr[mid+1]){
                end=mid;
            }
            else {
                start=mid+1;
            }
        }
        return start;
    }

    public static int findInMountainArray(int[] arr, int target){
        int peak=peakElement(arr);
        int ans=-1;
        ans=AscSearch(arr, 0, peak, target);
        if (ans==-1){
            ans=DesSearch(arr, peak+1, arr.length-1, target);
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,3,1};
        System.out.println(findInMountainArray(arr, 3));
    }

}
