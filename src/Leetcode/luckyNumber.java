package Leetcode;
//https://leetcode.com/problems/lucky-numbers-in-a-matrix/submissions/2117152553/
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class luckyNumber {
    public List<Integer> luckyNumbers(int[][] matrix){
        int m = matrix.length;
        int n = matrix[0].length;

        Set<Integer> minInRows = new HashSet<>();
        List<Integer> maxInCols = new ArrayList<>();
        List<Integer> solution = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            int minVal = matrix[i][0];
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] < minVal){
                    minVal = matrix[i][j];
                }
            }
            minInRows.add(minVal);
        }

        for (int i = 0; i < n; i++) {
            int maxVal = matrix[0][i];
            for (int j = 1; j < m; j++) {
                if (matrix[j][i] > maxVal){
                    maxVal = matrix[j][i];
                }
            }
            maxInCols.add(maxVal);
        }

        for (int val : maxInCols){
            if (minInRows.contains(val)){
                solution.add(val);
            }
        }
        return solution;
    }
}
