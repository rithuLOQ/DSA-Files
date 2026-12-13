package Leetcode;

import java.util.Arrays;
//https://leetcode.com/problems/defuse-the-bomb/submissions/2088216362/?envType=problem-list-v2&envId=wivsagi1
public class defuseTheBomb {
    public static int[] decrypt(int[] code, int k) {
        int[] arr = new int[code.length];
        int count = 0;

        if (k > 0){
            for (int i = 1; i < k+1; i++) {
                count+=code[i];
            }
            for (int i = 0; i < code.length; i++) {
                arr[i] = count;
                count = count - code[(i+1)%code.length] + code[(i+1+k)%code.length];
            }
            return arr;
        }

        else if (k < 0){
            int k1 = Math.abs(k);
            int n = code.length;

            int i = ((0 - k1) % n + n) % n;
            int times = 0;
            while (times < k1){
                count+=code[i];
                i = (i + 1) % n;
                times++;
            }
            for (int j = 0; j < arr.length; j++) {
                arr[j] = count;

                int removeIdx = ((j - k1) % n + n) % n;
                count = count - code[removeIdx] + code[j];
            }
            return arr;
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] code = {2,4,9,3};
        int[] result = decrypt(code, -2);
        System.out.println(Arrays.toString(result));
    }
}
