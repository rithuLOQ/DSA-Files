package Recursion;

public class main {
    public static int BS(int[] arr, int num){
        return helper(arr, num, 0, arr.length - 1);
    }

    private static int helper(int[] arr, int target, int start, int end) {
        if (start > end){
            return -1;
        }
        int mid = start + (end - start) / 2;
        if (arr[mid] > target){
           return helper(arr, target, start, mid - 1);
        } else if (arr[mid] < target) {
           return helper(arr, target, mid + 1, end);
        }
        return mid;
    }

    public static void main(String[] args) {
        System.out.println(BS(new int[]{-1,0,3,5,9,12}, 2));
    }
}
