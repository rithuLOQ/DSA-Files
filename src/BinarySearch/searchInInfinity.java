package BinarySearch;

public class searchInInfinity {
    public int searchElement(int[] arr, int target){
        int start=0;
        int end=1;
        while (target>arr[end]){
            int temp=end+1;
            end=end+(end-start+1)*2;
            start=temp;
        }
        return search(arr,start,end,target);
    }
    public int search(int[] arr, int start, int end, int target){
        while (start<=end){
            int mid = start + (end-start) / 2;
            if (target < arr[mid]){
                end = mid - 1;
            }
            else if (target > arr[mid]){
                start = mid + 1;
            }
            else {
                return mid;
            }
        }
        return -1;
    }
}
