package BinarySearch;

public class RotatedArray {
    public static int rotatedArr(int[] arr){
        int start=0;
        int end=arr.length-1;
        while (start<=end){
            int mid=start+(end-start)/2;
            if (arr[mid]>arr[start]){
                start=mid;
            } else if (arr[mid]<arr[start]) {
                end=mid-1;
            }
            else {
                start++;
            }
        }
        return arr[(end+1)%arr.length];
    }
    public static void main(String[] args) {
        int[] arr={1,2,3};
        System.out.println(rotatedArr(arr));
    }
}
