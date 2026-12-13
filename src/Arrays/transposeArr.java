package Arrays;
//https://leetcode.com/problems/transpose-matrix/
public class transposeArr {
    public static int[][] transpose(int[][] matrix) {
        if (matrix==null){
            return matrix;
        }
        int[][] transpose=new int[matrix[0].length][matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                transpose[j][i]=matrix[i][j];
            }
        }
        return transpose;
    }

    public static void main(String[] args) {
        int[][] matrix={{1}};
        transpose(matrix);
    }
}
