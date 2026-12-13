package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//https://leetcode.com/problems/spiral-matrix/submissions/2082180276/
public class spiral {
    public static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list = new ArrayList<>();
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (left <= right && top <= bottom){

            //Left to right
            for (int col = left; col <= right ; col++) {
                list.add(matrix[top][col]);
            }
            top++;

            //top to bottom
            for (int row = top; row <= bottom; row++){
                list.add(matrix[row][right]);
            }
            right--;

            //right to left
            //if case is required because sometimes the top>bottom so that the repetition of characters occur
            if (top <= bottom){
                for (int col = right; col >= left; col--) {
                    list.add(matrix[bottom][col]);
                }
                bottom--;
            }

            //bottom to top
            //Same check for left to right as well
            if (left <= right){
                for (int row = bottom; row >= top ; row--) {
                    list.add(matrix[row][left]);
                }
                left++;
            }
        }
        return list;
    }

    //https://leetcode.com/problems/spiral-matrix-ii/submissions/2082682616/
    public static int[][] generateMatrix(int n) {
        int[][] matrix = new int[n][n];
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;
        int count = 1;
        while (left <= right && top <= bottom){

            //Left to right
            for (int col = left; col <= right ; col++) {
                matrix[top][col] = count;
                count++;
            }
            top++;

            //top to bottom
            for (int row = top; row <= bottom; row++){
                matrix[row][right] = count;
                count++;
            }
            right--;

            //right to left
            //if case is required because sometimes the top>bottom so that the repetition of characters occur
            if (top <= bottom){
                for (int col = right; col >= left; col--) {
                    matrix[bottom][col] = count;
                    count++;
                }
                bottom--;
            }

            //bottom to top
            //Same check for left to right as well
            if (left <= right){
                for (int row = bottom; row >= top ; row--) {
                    matrix[row][left] = count;
                    count++;
                }
                left++;
            }
        }
        return matrix;
    }

    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };
        System.out.println(spiralOrder(matrix));
        int[][] mat2 = generateMatrix(3);
        for (int i = 0; i < mat2.length; i++){
            for (int j = 0; j < mat2.length; j++) {
                System.out.print(mat2[i][j] + " ");
            }
            System.out.println();
        }
    }
}
