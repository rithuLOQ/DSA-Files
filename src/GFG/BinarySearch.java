package GFG;

public class BinarySearch {
    //https://www.geeksforgeeks.org/problems/who-will-win-1587115621/1?page=1&category=Binary%20Search&sortBy=submissions
    public static boolean searchInSorted(int arr[], int k) {
        // Your code here
        int start=0;
        int end=arr.length-1;
        while (start<=end){
            int mid=start+(end-start)/2;
            if (arr[mid]>k){
                end=mid-1;
            }
            else if (arr[mid]<k){
                start=mid+1;
            }
            else {
                return true;
            }
        }
        return false;
    }
    //https://www.geeksforgeeks.org/problems/floor-in-a-sorted-array-1587115620/1
    public static int findFloor(int[] arr, int x) {
        // code here
        int start=0;
        int end=arr.length-1;
        while (start<=end){
            int mid=start+(end-start)/2;
            if (arr[mid]>x){
                end=mid-1;
            }
            else {
                start=mid+1;
            }
        }
        return end;
    }
    public static void main(String[] args) {
        int[] arr={1, 2, 8, 10, 10, 12, 19};
        System.out.println(findFloor(arr,0));
    }
}
