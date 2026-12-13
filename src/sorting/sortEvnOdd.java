package sorting;
import java.util.Arrays;
public class sortEvnOdd {
    //https://leetcode.com/problems/sort-even-and-odd-indices-independently/submissions/2075708787/
    public static int[] sortEvenOdd(int[] nums) {
        int[] odd;
        int[] even;
        if (nums.length % 2 == 0){
            odd = new int[nums.length/2];
            even = new int[nums.length/2];
        }
        else {
            odd = new int[nums.length/2];
            even = new int[odd.length + 1];
        }
        int Ei = 0;
        int Oi = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0){
                even[Ei] = nums[i];
                Ei++;
            }
            else {
                odd[Oi] = nums[i];
                Oi++;
            }
        }
        bubbleSort(even);
        bubbleSortDes(odd);
        Ei = 0;
        Oi = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0){
                nums[i] = even[Ei];
                Ei++;
            }
            else {
                nums[i] = odd[Oi];
                Oi++;
            }
        }
        return nums;
    }
    private static void bubbleSort(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 1; j < arr.length - i; j++) {
                if (arr[j] < arr[j-1]){
                    swap(arr, j, j-1);
                }
            }
        }
    }
    private static void bubbleSortDes(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 1; j < arr.length - i; j++) {
                if (arr[j] > arr[j-1]){
                    swap(arr, j, j-1);
                }
            }
        }
    }
    static void swap(int[] arr, int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    public static void main(String[] args) {
        int[] result=sortEvenOdd(new int[]{2, 1});
        System.out.println(Arrays.toString(result));

    }
}
