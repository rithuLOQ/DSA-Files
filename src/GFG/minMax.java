package GFG;

import java.util.ArrayList;
import java.util.List;
//https://www.geeksforgeeks.org/problems/find-minimum-and-maximum-element-in-an-array4428/1
public class minMax {
    public static List<Integer> getMinMax(int[] arr) {
        // code Here
        int max=arr[0];
        int min=arr[0];
        List<Integer> nums=new ArrayList<>();
        for (int i=0;i<arr.length;i++){
            if (arr[i]>max) {
                max=arr[i];
            }
            if (arr[i]<min){
                min=arr[i];
            }
        }
        nums.add(min);
        nums.add(max);
        return nums;
    }

    public static void main(String[] args) {
        int[] arr={1, 4, 3, -5, -4, 8, 6};
        System.out.println(getMinMax(arr));
    }
}
