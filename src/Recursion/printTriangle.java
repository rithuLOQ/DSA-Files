package Recursion;

import java.util.Arrays;
//https://leetcode.com/problems/find-triangular-sum-of-an-array/
public class printTriangle {
    static void triangleSum(int[] arr){
        if (arr.length<=1){
            return;
        }
        int[] temp=new int[arr.length-1];
        for (int i=0;i<temp.length;i++){
            int index=(arr[i]+arr[i+1]);
            temp[i]=index;
        }
        triangleSum(temp);
        System.out.println(Arrays.toString(temp));
    }
    public static int triangularSum(int[] arr){
        if (arr.length==1){
            return arr[0];
        }
        int[] temp=new int[arr.length-1];
        for (int i=0;i<temp.length;i++){
            int index=(arr[i]+arr[i+1])%10;
            temp[i]=index;
        }
        return triangularSum(temp);
        //once the last root of the tree arrives the last root or top of the stack returns 8 and
        // remaining stack elements also forwards the returned value
    }
    public int triangularSumTC(int[] nums) {
        int n = nums.length;

        for(int i = n; i>1; i--) {
            for(int j = 0; j<i-1; j++)
                nums[j] = (nums[j] + nums[j+1])%10;
        }

        return nums[0];
    }
    public static void main(String[] args) {
        int[] arr={1, 2, 3, 4, 5};
        System.out.println(triangularSum(arr));
        //triangleSum(arr);
    }
}
