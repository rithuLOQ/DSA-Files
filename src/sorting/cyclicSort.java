package sorting;

import java.util.Arrays;

public class cyclicSort {
    public static void cyclic(int[] arr) {
        int i = 0;
        while (i < arr.length) {
            // 1. Calculate the intended target index
            int correct = arr[i] - 1;

            // 2. GUARD CONDITION: Only process if the number is in the valid range [1, arr.length]
            // This prevents ArrayIndexOutOfBoundsExceptions for 0, negatives, or large numbers.
            if (arr[i] > 0 && arr[i] <= arr.length && arr[i] != arr[correct]) {
                swap(arr, i, correct); // Swap it to its rightful home 🏡
            } else {
                i++; // Move to the next element if it's already correct, a duplicate, or out of range
            }
        }
    }

        //my working code
//        int i=0;
//        while (i>=0){
//            int correct=arr[i]-1;
//            if (arr[i]!=i+1){
//                swap(arr,i,correct);
//            }
//            if (arr[i]==i+1){
//                i++;
//            }
//            if (i== arr.length){
//                break;
//            }
//        }

    static void swap(int[] arr, int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public static void main(String[] args) {
        int[] arr={3,5,2,4};
        cyclic(arr);
        System.out.println(Arrays.toString(arr));
    }
}