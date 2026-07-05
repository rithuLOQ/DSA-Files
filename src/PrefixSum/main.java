package PrefixSum;

import java.util.Arrays;

public class main {
    public static int[] prefixSumWithNewArr(int[] arr){
        int[] newArr=new int[arr.length];
        newArr[0]=arr[0];
        for (int i=1;i<arr.length;i++){
            newArr[i]=arr[i]+newArr[i-1];
        }
        return newArr;
    }
    public static int[] prefixSumWithoutArr(int[] arr){
        for (int i = 1; i < arr.length; i++) {
            arr[i]=arr[i-1]+arr[i];
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr={3,7,2,5,8};
        System.out.println(Arrays.toString(prefixSumWithoutArr(arr)));
    }
}
