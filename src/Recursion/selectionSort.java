package Recursion;

import java.util.Arrays;

public class selectionSort {
    static void selectionSorting(int[] arr,int r,int c, int max){
        if (r==0){
            return;
        }
        if (r>c){
            if (arr[c]>arr[max]){
                selectionSorting(arr,r,c+1,c);
            }
            else {
                selectionSorting(arr,r,c+1,max);
            }
        }
        else{
            int temp=arr[max];
            arr[max]=arr[r-1];
            arr[r-1]=temp;
        }
        selectionSorting(arr,r-1,0,max);
    }

    public static void main(String[] args) {
        int[] arr={4,3,2,1};
        selectionSorting(arr,arr.length,0,0);
        System.out.println(Arrays.toString(arr));
    }
}
