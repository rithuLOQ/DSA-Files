package Recursion;

public class binarySearchRec {
    static int rotatedBinarySearch(int[] arr,int target, int start,int end){
        if (start>end){
            return -1;
        }
           int mid=start+(end-start)/2;
           if (arr[mid]==target){
               return mid;
           }
            if (arr[start]<=arr[mid]){
                if (target<=arr[mid]&&target>=arr[start]){
                    return rotatedBinarySearch(arr,target,start,mid-1);
                }
                else {
                    return rotatedBinarySearch(arr,target,mid+1,end);
                }
            }
            if (arr[end]>=target && arr[mid]<target){
                return rotatedBinarySearch(arr,target,mid+1,end);
            }
            else {
                return rotatedBinarySearch(arr,target,start,mid-1);
            }
    }

    public static void main(String[] args) {
        int[] arr={5,6,7,8,9,1,2,3};
        System.out.println(rotatedBinarySearch(arr,9,0,arr.length-1));
    }

}
