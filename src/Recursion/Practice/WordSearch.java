package Recursion.Practice;

public class WordSearch {
    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (dfs(board, word, i, j, 0)){
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int row, int column, int index) {
        if (index == word.length()){
            return true;
        }
        if(row < 0 || row > board.length || column < 0 || column > board[0].length || word.charAt(index) != board[row][column]){
            return false;
        }
        char temp = board[row][column];
        board[row][column] = '#';
        Boolean result =
                dfs(board, word, row - 1, column, index++) ||
                dfs(board, word, row + 1, column, index++) ||
                dfs(board, word, row, column - 1, index++) ||
                dfs(board, word, row, column + 1, index++);

        board[row][column] = temp;
        return result;
    }
}
