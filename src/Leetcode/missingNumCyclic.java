package Leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class missingNumCyclic {
    public static int missingNumber(int[] arr) {
       int i=0;
       while (i<arr.length){
           if(arr[i]<arr.length && arr[i]!=arr[arr[i]]){
               //arr[i]<arr.length means the element should be less than the length of array
               //because we need to ignore those elements which are equal to or greater than arr.length
               //so that the array will be sorted correctly at the end
               swap(arr,i,arr[i]);
           }
           else {
               i++;
           }
       }
       for (int index=0;index<arr.length;index++){
           if (index!=arr[index]){
               //since the elements start from the 0 to n similar to indexes
               //if something is been not in this parallelism then thats the element which is missing
               return arr[index]+1;
           }
       }
       return -1;
    }
    public static List<Integer> findDisappearedNumbers(int[] arr){
        List<Integer> nums=new ArrayList<>();
        int i=0;
       while (i<arr.length){
            if (arr[i]<=arr.length && arr[i]!=arr[arr[i]-1]){
                swap(arr,i,arr[i]-1);
            }
            else{
                i++;
            }
        }
        for(int index=0;index<arr.length;index++){
            if (arr[index]!=index+1){
                nums.add(index+1);
            }
        }
        return nums;
    }
    static void swap(int[] arr, int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public static void main(String[] args) {
        int[] arr={1};
        int[] arr1={4,3,2,7,8,2,3,1};
        System.out.println(missingNumber(arr));
        System.out.println(findDisappearedNumbers(arr1));
    }
}
