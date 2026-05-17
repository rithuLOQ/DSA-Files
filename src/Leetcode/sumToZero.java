package Leetcode;

import java.util.Arrays;
//https://leetcode.com/problems/find-n-unique-integers-sum-up-to-zero/submissions/1941914954/
public class sumToZero {
    public static int[] sumZero(int n) {
        //Create an array with the size of n
        int[] arr=new int[n];
        //Sum of values till last index -1 of arr because to subtract it from 0 to get a negative value that equals the
        // sum of all elements of arr to zero
        int sumOfValues=0;
        //this loop runs from index 0 to last index - 1
        for (int i=0;i<n-1;i++){
            //i+1 because the array should return 1 and -1 if n is 2
            //thats why if 0 index then 1 will be stored
            sumOfValues+=i+1;
            arr[i]=i+1;
        }
        //Last index would be 0 - (sum of all index from 0 to last index - 1)
        //Which gives a negative value that helos to get 0 after summing up all the elements of the array
        arr[arr.length-1]=0-sumOfValues;
        return arr;
    }

    public static void main(String[] args) {
        int n=1;
        int[] arr=sumZero(n);
        System.out.println(Arrays.toString(arr));
    }
}
