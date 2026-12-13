package sorting.Practice;

import java.util.Arrays;

public class bubbleSortPractice {
    public static void sort(int[] arr){
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < n - i; j++) {
                if (arr[j] < arr[j - 1]){
                    swap(arr, j, j-1);
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    private static void swap(int[] arr, int j, int i) {
        int temp = arr[j];
        arr[j] = arr[i];
        arr[i] = temp;
    }

    public static void main(String[] args) {
        sort(new int[]{5,4,3,2,1});
    }
}
