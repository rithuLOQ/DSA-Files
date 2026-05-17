package Leetcode;
//https://leetcode.com/problems/counting-bits/
import java.util.Arrays;

public class arrayCountBits {
    public static int[] countBits(int n) {
        int[] arr=new int[n+1];
        for(int i=0;i<=n;i++){
            //Counts the number of 1
            int count=0;
            //the i value will be changed in while loop. so initially stored in a variable to use that variable to rightshift and take the values
            int og=i;
            while (og>0){
                if ((og&1)==1){
                    count++;
                }
                og=og>>1;
            }
            arr[i]=count;
        }
        return arr;
    }
//By LeetCode
    //My Detailed breakdown is in page 76 in the notebook
//class Solution {
//    public int[] countBits(int n) {
//        int[] ans = new int[n + 1];
//        for (int i = 1; i <= n; i++) {
//            ans[i] = ans[i >> 1] + (i & 1);
//        }
//        return ans;
//    }
//}
    public static void main(String[] args) {
        int num=5;
        System.out.println(Arrays.toString(countBits(num)));
        System.out.println(2&1);
    }
}
