package SlidingWindow;
//https://leetcode.com/problems/maximum-average-subarray-i/?envType=problem-list-v2&envId=sliding-window
public class Main {
    public static int slidingWindow(int[] arr, int k){
        int n = arr.length;
        if (n <= k){
            return -1;
        }
        int max_val = 0;
        for (int i = 0; i < k; i++) {
            max_val+=arr[i];
        }

        int window = max_val;
        for (int i = k; i < n; i++) {
            window = window + arr[i] - arr[i-k];
            max_val = Math.max(max_val, window);
        }
        return max_val;
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, -1, 0, 3};
        System.out.println(slidingWindow(arr, 3));
    }
}
