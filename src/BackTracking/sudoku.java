package BackTracking;

public class sudoku {

    public static void main(String[] args) {
        int[][] board = {
                {0, 0, 0, 0, 0, 0, 0, 0, 0},
                {6, 8, 0, 9, 0, 5, 4, 0, 0},
                {0, 0, 0, 0, 0, 3, 0, 7, 1},
                {4, 7, 0, 0, 0, 0, 8, 0, 6},
                {1, 0, 2, 0, 0, 8, 0, 0, 0},
                {0, 0, 0, 0, 6, 4, 1, 0, 2},
                {7, 0, 6, 3, 4, 0, 0, 1, 0},
                {3, 0, 5, 8, 0, 0, 0, 0, 0},
                {0, 9, 0, 2, 0, 0, 7, 0, 0}
        };
        if (sudokuSolver(board)){
            printBoard(board);
        }
    }

    private static void printBoard(int[][] board) {
        for (int i = 0; i < board.length; i++) {
            if (i % 3 == 0){
                System.out.println();
            }
            for (int j = 0; j < board.length; j++) {
                if (j % 3 == 0){
                    System.out.print(" ");
                }
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    //    private static boolean sudokuSolver(int[][] board) {
//        boolean emptyLeft = true;
//        int row = -1;
//        int col = -1;
//        for (int r = 0; r < board.length; r++){
//            for (int c = 0; c < board.length; c++) {
//                if (board[r][c] == 0){
//                    emptyLeft = false;
//                    row = r;
//                    col = c;
//                    break;
//                }
//            }
//            if (emptyLeft == false){
//                break;
//            }
//        }
//        if (emptyLeft == true){
//            return true;
//        }
//        for (int i = 1; i <= 9; i++) {
//            if (isSafe(board, row, col, i)){
//                board[row][col] = i;
//                if (sudokuSolver(board)){
//                    return true;
//                }
//                else {
//                    board[row][col] = 0;
//                }
//            }
//        }
//        return false;
//    }
//
//    private static boolean isSafe(int[][] board, int row, int col, int val) {
//        for (int i = 0; i < board.length; i++) {
//            if (board[i][col] == val){
//                return false;
//            }
//        }
//        for (int i = 0; i < board.length; i++) {
//            if (board[row][i] == val){
//                return false;
//            }
//        }
//        int sqrt = (int) Math.sqrt(board.length);
//        int rowStart = row - (row % sqrt);
//        int colStart = col - (col % sqrt);
//        for (int i = rowStart; i < rowStart + sqrt; i++) {
//            for (int j = colStart; j < colStart + sqrt; j++) {
//                if (board[i][j] == val){
//                    return false;
//                }
//            }
//        }
//        return true;
//    }
//
//    private static void printBoard(int[][] board) {
//        for (int i = 0; i < board.length; i++) {
//            if (i % 3 == 0){
//                System.out.println();
//            }
//            for (int j = 0; j < board.length; j++) {
//                if (j % 3 == 0) {
//                    System.out.print(" ");
//                }
//                System.out.print(board[i][j] + " ");
//            }
//            System.out.println();
//        }
//    }
    public static boolean sudokuSolver(int[][] board){
        int row = -1;
        int col = -1;
        boolean noEmptyLeft = true;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                if (board[i][j] == 0){
                    row = i;
                    col = j;
                    noEmptyLeft = false;
                    break;
                }
            }
            if (noEmptyLeft == false){
                break;
            }
        }
        if (noEmptyLeft == true){
            return true;
        }
        for (int value = 1; value <= 9; value++) {
            if (isSafe(board, row, col, value)){
                board[row][col] = value;
                if (sudokuSolver(board)){
                    return true;
                }
                else {
                    board[row][col] = 0;
                }
            }
        }
        return false;
    }

    private static boolean isSafe(int[][] board, int row, int col, int value) {
        for (int i = 0; i < board.length; i++) {
            if (board[i][col] == value){
                return false;
            }
        }

        for (int i = 0; i < board.length; i++) {
            if (board[row][i] == value){
                return false;
            }
        }

        int sqrt = (int) Math.sqrt(board.length);
        int rowStart = row - (row % sqrt);
        int colStart = col - (col % sqrt);
        for (int i = rowStart; i < rowStart + sqrt; i++) {
            for (int j = colStart; j < colStart + sqrt; j++) {
                if (board[i][j] == value){
                    return false;
                }
            }
        }
        return true;
    }
}
