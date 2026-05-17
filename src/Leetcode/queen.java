package Leetcode;
import java.util.*;
//https://leetcode.com/submissions/detail/2000628494/
public class queen {
        public List<List<String>> solveNQueens(int n) {
            List<List<String>> result = new ArrayList<>();
            char[][] board = new char[n][n];

            // Initialize the board with '.' empty spaces
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    board[i][j] = '.';
                }
            }

            solve(board, 0, result);
            return result;
        }

        private void solve(char[][] board, int row, List<List<String>> result) {
            // Base case: All queens are placed 👑
            if (row == board.length) {
                result.add(construct(board));
                return;
            }

            for (int col = 0; col < board.length; col++) {
                if (isSafe(board, row, col)) {
                    board[row][col] = 'Q';       // Place queen
                    solve(board, row + 1, result); // Recurse
                    board[row][col] = '.';       // Backtrack ⏪
                }
            }
        }

        private boolean isSafe(char[][] board, int row, int col) {
            // Check vertical column
            for (int i = 0; i < row; i++) {
                if (board[i][col] == 'Q') return false;
            }

            // Diagonal left ↖️
            int maxLeft = Math.min(row, col);
            for (int i = 1; i <= maxLeft; i++) {
                if (board[row - i][col - i] == 'Q') return false;
            }

            // Diagonal right ↗️
            int maxRight = Math.min(row, board.length - col - 1);
            for (int i = 1; i <= maxRight; i++) {
                if (board[row - i][col + i] == 'Q') return false;
            }

            return true;
        }

        // Helper method to convert char[][] into the required List of Strings 📝
        private List<String> construct(char[][] board) {
            List<String> path = new ArrayList<>();
            for (int i = 0; i < board.length; i++) {
                path.add(new String(board[i]));
            }
            return path;
        }

}
