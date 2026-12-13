package sorting.Practice;

import java.util.Arrays;

public class selectionSortPractive {
    void sort(int[] arr){
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int limit = n - i - 1;
            maximum(arr, 0, limit);
        }
        System.out.println(Arrays.toString(arr));
    }

    private void maximum(int[] arr, int index, int limit) {
        int max = 0;
        for (int j = index; j <= limit; j++) {
            if (arr[j] > arr[max]){
                max = j;
            }
        }
        swap(arr, max, limit);
    }

    private void swap(int[] arr, int max, int j) {
        int temp = arr[max];
        arr[max] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        selectionSortPractive ss = new selectionSortPractive();
        ss.sort(new int[]{5,4,3,2,1});
    }

}
