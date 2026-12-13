package Arrays;

public class rotatedArray {
    public static int search(int[] arr, int target) {
        int start=0;
        int end=arr.length-1;
        while (start<end){
            int mid=start+((end-start)/2);
            if (arr[mid]>arr[mid+1]){
                end=mid;
            } else {
                start=mid+1;
            }
        }
        return -1;
    }
    public static int pivot(int[] arr){
        int start = 0;
        int end = arr.length - 1;
        while (start <= end){
            int mid = start + (end - start) / 2;
            if (mid < end && arr[mid] > arr[mid+1]){
                return mid;
            }
            if (mid > start && arr[mid] < arr[mid-1]){
                return mid - 1;
            }
            if (arr[start] <= arr[mid]){
                start = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }
        return -1;
    }

    //https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/description/?__cf_chl_f_tk=q99Xw6NkAbpoYvi5JcLPpkaFH3thd4d6Y.fNE9s_pGg-1783446103-1.0.1.1-vyyUt.cvB5ivK7csLlngTJj3J578ObEstjw4S5R0yWQ
    
    public static int findMin(int[] arr){
        int start = 0;
        int end = arr.length - 1;
        while (start <= end){
            if (arr[start] <= arr[end]) {
                return arr[start];
            }
            int mid = start + (end - start) / 2;
            if (mid < end && arr[mid] > arr[mid+1]){
                return arr[(mid + 1)];
            }
            if (mid > start && arr[mid] < arr[mid-1]){
                return arr[mid];
            }
            if (arr[start] <= arr[mid]){
                start = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr={11,13,15,17};
        System.out.println(findMin(arr));
    }
}
