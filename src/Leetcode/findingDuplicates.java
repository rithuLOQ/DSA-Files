package Leetcode;

import java.util.ArrayList;
import java.util.List;

public class findingDuplicates {
    //https://leetcode.com/problems/find-the-duplicate-number/submissions/1865601862/
    public static int findDuplicate(int[] arr){
        int i=0;
        int j=0;
        while (i<arr.length){
            if (arr[i]<=arr.length && arr[i]!=arr[arr[i]-1]){
                swap(arr,i,arr[i]-1);
            }
            else{
                i++;
            }
        }
        //simple. if the value is not index+1 then the num inside that is repeated
        for (int index=0;index<arr.length;index++){
            if (index!=arr[index]-1){
                return arr[index];
            }
        }
        return -1;
    }
    //method 2 with less time complexity
    public static int findDuplicateM2(int[] arr){
        int i=0;
        while (i<arr.length){
            //this adds the check in first itself because to avoid those for loop in method 1
            if (arr[i]!=i+1){//what it does is checks if the value = index+1 as we know in cyclic sort range(1,n)
                //enters when the element isn't in the correct position
                if (arr[i]!=arr[arr[i]-1]){
                    //enters if the value is not equal to arr[value-1]
                    swap(arr,i,arr[i]-1);
                }
                else{
                    //enters if it finds the duplicate number
                    return arr[i];
                }
            }
            else {
                //enters if the element is in its correct position
                i++;
            }
        }
        return -1;
    }
    static void swap(int[] arr, int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public static List<Integer> findAllDuplicate(int[] arr){
        int i=0;
        while (i<arr.length){
            int correct=arr[i]-1;
            if (arr[i]!=arr[correct]){
                swap(arr,i,correct);
            }
            else{
                i++;
            }
        }
        List<Integer> j=new ArrayList<>();
        for (int index=0;index<arr.length;index++){
            if (index+1!=arr[index]){
                j.add(arr[index]);
            }
        }
        return j;
    }
    public static List<Integer> findAllDuplicateM2(int[] arr){
        int i=0;
        List<Integer> j=new ArrayList<>();
        while (i<arr.length){
            if (arr[i]!=i+1){
                if (arr[i]<=arr.length && arr[i]!=arr[arr[i]-1]){
                    swap(arr,i,arr[i]-1);
                }
                else{
                    j.addLast(arr[i]);
                }
            }
            else {
                i++;
            }
        }
        return j;
    }
    public static void main(String[] args) {
        int[] arr={1,3,4,2,2};
        int[] arr1={4,3,2,7,8,2,3,1};
        System.out.println(findDuplicate(arr));
        System.out.println(findDuplicateM2(arr));
        System.out.println(findAllDuplicate(arr1));
        System.out.println(findAllDuplicateM2(arr1));
    }
}
