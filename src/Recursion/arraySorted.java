package Recursion;
//https://www.geeksforgeeks.org/problems/check-if-an-array-is-sorted0701/1
public class arraySorted {
    public static boolean isSorted(int[] arr) {
        // code here
        for (int i=0;i<arr.length-1;i++){
            if (arr[i]<arr[i+1]){
                continue;
            }
            else {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] arr={3,4,5};
        System.out.println(isSorted(arr));
    }
}
