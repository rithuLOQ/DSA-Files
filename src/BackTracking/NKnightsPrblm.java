package BackTracking;

public class NKnightsPrblm {
    public static void main(String[] args) {
        int n=4;
        boolean[][] board=new boolean[n][n];
        NKnights(board, 0,0,4);
    }
    public static void NKnights(boolean[][] board, int row, int col, int knights){
        //Number of knights remaining is 0
        if(knights==0){
            printBoard(board);
            System.out.println();
            return;
        }
        //if the pointer is at last row and column then skip the recursion to avoid out of bound error
        if (row == board.length-1 && col == board.length){
            return;
        }
        //if the pointer in any row is in its last column then move to the next row
        if (col == board.length){
            NKnights(board, row+1, 0, knights);
            return;
        }
        //if the spot is safe by avoiding the collision with other knights then place the knight
        if (isSafe(board,row,col)){
            board[row][col]=true;
            NKnights(board, row, col+1, knights-1);
            //backtracks if the future knights dont get proper place
            board[row][col]=false;
        }
        //If the place is not safe then move to next column
        NKnights(board, row, col+1, knights);
    }
    private static boolean isSafe(boolean[][] board,int row, int col){
        //the first if statement "isValid" is there because to check whether the row-1or2 , col-1or2 operations are feasible to do. we cant do row-1 from first row right!!
        //These 4 places represents the places that are above the current place. because below it is empty here after only the steps need to be taken
        if (isValid(board,row-2,col-1)){
            if (board[row-2][col-1]){
                return false;
            }
        }
        if (isValid(board,row-1,col-2)){
            if (board[row-1][col-2]){
                return false;
            }
        }
        if (isValid(board,row-2,col+1)) {
            if (board[row - 2][col + 1]) {
                return false;
            }
        }
        if (isValid(board,row-1,col+2)) {
            if (board[row - 1][col + 2]) {
                return false;
            }
        }
            return true;
        }
    private static boolean isValid(boolean[][] board,int row,int col){
        //checks if row and columns are within the range of the board
        if (row >= 0 && row < board.length && col >= 0 && col < board.length){
            return true;
        }
        return false;
    }
    //Print the board
    private static void printBoard(boolean[][] board){
        for (boolean[] arr : board){
            for (boolean element : arr){
                if (element){
                    System.out.print("K ");
                }
                else{
                    System.out.print("X ");
                }
            }
            System.out.println();
        }
    }
}
