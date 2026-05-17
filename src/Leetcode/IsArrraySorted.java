package Leetcode;

public class IsArrraySorted {
    static boolean checkSorted(int[] arr,int n){
        if (n==arr.length-1){
            return true;
        }
        if (arr[n]<arr[n+1]){
            return checkSorted(arr,n+1);
        }
        return false;
    }
    //by kunal
    static boolean checkSorted1(int[] arr,int n){
        if (n== arr.length-1){
            return true;
        }
        return arr[n]<arr[n+1] && checkSorted1(arr,n+1);
    }
    public static void main(String[] args) {
        int[] arr={1,2,4,9,12};
        System.out.println(checkSorted(arr,0));
        System.out.println(checkSorted1(arr,0));
    }
}
