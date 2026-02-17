package GFG;

import java.util.Arrays;
//https://www.geeksforgeeks.org/problems/sort-an-array-of-0s-1s-and-2s4231/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=bottom_sticky_on_article
public class sortingNoAlg {
    public static void sort012(int[] arr) {
        // code here
        int index=0;
        for (int i=0;i<3;i++){
            for (int j=0;j<arr.length;j++){
                if (arr[j]==i){
                    swap(arr,index,j);
                    index++;
                }
            }
        }
    }
    static void swap(int[] arr, int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public static void main(String[] args) {
        int[] arr={0, 1, 1, 0, 1, 2, 1, 2, 0, 0, 0, 1};
        sort012(arr);
        System.out.println(Arrays.toString(arr));
    }
}
