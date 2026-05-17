package Leetcode;

import java.util.Arrays;

public class plusONE {
    public static int[] plusOne(int[] arr) {
        int num = 0;

        for (int i = 0; i < arr.length; i++) {
            num = (num * 10) + arr[i];
        }
        num += 1;
        if (arr.length != (int) Math.log10(num)+1) {
            int[] arr1 = new int[arr.length + 1];
            for (int i = (int) Math.log10(num); i >= 0; i--) {
                arr1[i] = num % 10;
                num /= 10;
            }
            return arr1;
        }
        for (int i = arr.length - 1; i >= 0; i--) {
            arr[i] = num % 10;
            num /= 10;
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr={4,2,3};
        System.out.println(Arrays.toString(plusOne(arr)));
    }
}
