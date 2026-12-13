package sorting.Practice;

import java.util.Arrays;

public class cyclicSortPractice {
    public static void sort(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != arr[arr[i]]){
                swap(arr, i, arr[i]);
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    private static void swap(int[] arr, int x, int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }

    public static void main(String[] args) {
        sort(new int[]{5,4,3,2,1,0});
    }
}
