package BackTracking;
//Refer page 71 for better explanation
public class nQueens {
    private static int nQueenProblems(boolean[][] board, int row) {
        if (row == board.length){
            printBoard(board);
            System.out.println();
            return 1;
        }
        int count = 0;
        for (int col = 0; col < board[0].length; col++) {
            if (isSafe(board, row, col)){
                board[row][col] = true;
                count += nQueenProblems(board, row + 1);
                board[row][col] = false;
            }
        }
        return count;
    }

    private static boolean isSafe(boolean[][] board, int row, int col) {
        for (int i = 0; i < row; i++) {
            if (board[i][col]){
                return false;
            }
        }
        int minLeft = Math.min(row, col);
        for (int i = 1; i <= minLeft ; i++) {
            if (board[row - i][col - i]){
                return false;
            }
        }
        int minRight = Math.min(row, board.length - col - 1);
        for (int i = 1; i <= minRight; i++) {
            if (board[row - i][col + i]){
                return false;
            }
        }
        return true;
    }

    private static void printBoard(boolean[][] board) {
        for (boolean[] row : board){
            for (boolean element : row){
                if (element){
                    System.out.print("Q ");
                }
                else {
                    System.out.print("X ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n=16;
        boolean[][] board=new boolean[n][n];
        System.out.println(nQueenProblems(board,0));
    }


}

/*
public static int nQueenProblems(boolean[][] board, int row){
        //The base condition when the row number hits max rownum + 1
        // then return the board
        if(row== board.length){
            printBoard(board);
            System.out.println();
            return 1;
        }
        int count=0;
        for (int col = 0; col < board.length; col++) {
            if (isSafe(board,row,col)){
                board[row][col]=true;
                count+=nQueenProblems(board, row+1);
                board[row][col]=false;
            }
        }
        return count;
    }

    private static boolean isSafe(boolean[][]board, int row,int col){
        //check vertical
        for (int i = 0; i < row; i++) {
          if(board[i][col]){
              return false;
          }
        }
        //diagonal left.
        //We have to check the above diagonal values from the current place so doing row-1 and col-1 for left side diagonal
        //in some case like in 5x5 matrix from 2,3 we cant go to first col which is 0 in diagonal so take min from row and col
        int minLeft=Math.min(row,col);
        for (int i=1; i<=minLeft;i++){
            if (board[row-i][col-i]){
                return false;
            }
        }
        //diagonal right
        //the total number of columns in matrix from current column is boardlength-column-1
        int minright=Math.min(row,board.length-col-1);
        for (int i = 1; i <= minright; i++) {
            if (board[row-i][col+i]){
                return false;
            }

        }
        return true;
    }

    private static void printBoard(boolean[][] board){
        for (boolean[] arr : board){
            for (boolean element : arr){
                if (element){
                    System.out.print("Q ");
                }
                else{
                    System.out.print("X ");
                }
            }
            System.out.println();
        }
    }
 */
