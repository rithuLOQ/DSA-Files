package Leetcode;

public class firstPositiveMissing {
    //https://leetcode.com/problems/first-missing-positive/submissions/1865849506/
    //same code as missing number
    public static int firstMissingPositive(int[] arr) {
        int i=0;
        while (i<arr.length){
            //the extra we add is to ignore the negative numbers because the algorithm is working based on the value and the indexes
            //since there are no negative indexes. they're ignored and treat as the numbers greater than arr.length
            //the negative and greater numbers are placed in the missing numbers at end of the sorting
            //helps us to find the missing first positive number
            if (arr[i]>0 &&arr[i]<arr.length&& arr[i]!=arr[arr[i]-1]){
                swap(arr,i,arr[i]-1);
            }
            else{
                i++;
            }
        }
        //simple. if the value is not index+1 then the num inside that is repeated
        for (int index=0;index<arr.length;index++){
            if (index!=arr[index]-1){
                return index+1;
            }
        }
        //the arr.length+1 is because the question is asking the first postive number that is missing eventhough the array is sorted correctly
        //so in a sorted array the first positive number that would be missing is arr.length + 1. since the range of numbers is 1,n
        // else it would have been arr.length if range of number is 0,n
        return arr.length+1;
    }
    static void swap(int[] arr, int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public static void main(String[] args) {
        int[] arr={1};
        System.out.println(firstMissingPositive(arr));
    }
}
