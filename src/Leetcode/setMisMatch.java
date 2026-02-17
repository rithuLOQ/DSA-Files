package Leetcode;

import java.util.Arrays;
//https://leetcode.com/problems/set-mismatch/submissions/1865692456/
public class setMisMatch {
    public static int[] findErrorNums(int[] arr) {
        int[] arr1={0,0};
        int i=0;
        while (i<arr.length){
            //it does normal cyclic sort at the beginning because all the element will be settle down in its correct position
                if (arr[i]!=arr[arr[i]-1]){
                    swap(arr,i,arr[i]-1);
                }
            else {
                i++;
            }
        }
        //since every element is settled in its position.
        //now the for loop is implemented because if the value is not equal to index+1 then that is going to be a repeated number
        //the array should be {value repeated , actual value}. the value repeated is value inside the array.
        //the index+1 is value supposed to be there in the array
        for (int index=0;index<arr.length;index++){
            if (arr[index]!=index+1){
                return new int[]{arr[index],index+1};
            }
        }
        return arr1;
    }
    static void swap(int[] arr, int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public static void main(String[] args) {
        int[] arr={8,7,3,5,3,6,1,4};
        System.out.println(Arrays.toString(findErrorNums(arr)));
    }
}
