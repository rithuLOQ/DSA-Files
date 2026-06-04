package Leetcode;

import java.util.Arrays;

public class findingDegrees {
    public static int[] findDegrees(int[][] matrix) {
        int[] newArr=new int[matrix.length];
        for (int i = 0; i < matrix[0].length; i++) {
            int count=0;
            for (int j = 0; j < matrix.length; j++) {
                count+=matrix[j][i];
            }
            newArr[i]=count;
        }
        return newArr;
    }

    public static void main(String[] args) {
        int[][] matrix={{0}};
        int[] arr=findDegrees(matrix);
        System.out.println(Arrays.toString(arr));
    }
}
