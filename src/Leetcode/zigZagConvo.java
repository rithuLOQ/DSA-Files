package Leetcode;

/**
 * -----------------------------------------------------------------------------
 * PROBLEM: LEETCODE 6 - ZIGZAG CONVERSION
 * * ARCHITECTURAL COMPARISON: WHY METHOD 2 WINS OVER METHOD 1
 * * 1. SPACE EFFICIENCY:
 * - Method 1 creates a fixed 2D grid matrix of size [numRows][s.length()].
 * If s has 1,000 characters and numRows is 5, it allocates 5,000 slots.
 * Because a zigzag pattern is mostly empty space, ~80% of this matrix is 
 * wasted memory filled with '\0' characters. Space: O(numRows * N).
 * - Method 2 completely eliminates columns! It only creates an array of 
 * numRows StringBuilders. It stores exactly N characters across all buckets. 
 * No wasted padding slots. Space: O(N).
 * * 2. TIME EFFICIENCY:
 * - Method 1 must scan through every single cell of that massive 2D matrix 
 * at the end to extract the answer. It wastes CPU cycles reading empty 
 * '\0' cells. Time: O(numRows * N).
 * - Method 2 travels through the string exactly once to distribute characters, 
 * and then combines the buckets sequentially. It never processes a single 
 * blank space. Time: O(N).
 * -----------------------------------------------------------------------------
 */
public class zigZagConvo {

    /**
     * METHOD 1: The 2D Grid Simulation Approach
     * * CRITIQUE: Visually intuitive but highly inefficient. 
     * Wastes massive memory on empty cells and wastes time scanning them.
     */
    public static String convert1(String s, int numRows) {
        // Base Case: No zigzag pattern can be formed if there's 1 row 
        // or if the string is too short to bend.
        if (numRows == 1 || s.length() <= numRows) {
            return s;
        }

        // DISADVANTAGE: Allocates a massive 2D matrix layout. 
        // Most of this memory footprint remains empty placeholder elements ('\0').
        char[][] arr = new char[numRows][s.length()];
        int i = 0;   // Pointer to traverse through string 's'
        int row = 0; // Pointer to track the current vertical row
        int col = 0; // Pointer to track the current horizontal column

        // Loop through the entire string to build the grid
        while (i < s.length()) {
            // STEP A: If we are at the top row, move straight DOWNWARD
            if (row == 0) {
                while (row != numRows - 1 && i < s.length()) {
                    arr[row][col] = s.charAt(i);
                    i++;
                    row++;
                    col++;
                }
            }
            // STEP B: If we reach the bottom row, move diagonally UPWARD
            if (row == numRows - 1) {
                while (row != 0 && i < s.length()) {
                    arr[row][col] = s.charAt(i);
                    i++;
                    row--;
                    col++;
                }
            }
        }

        // DISADVANTAGE: The nested loop below forces the CPU to check all empty 
        // matrix cells row-by-row, dragging down execution performance.
        StringBuilder finalChar = new StringBuilder();
        for (int j = 0; j < numRows; j++) {
            for (int k = 0; k < arr[0].length; k++) {
                // Check if the current cell contains an actual character
                if (arr[j][k] != '\0') {
                    finalChar.append(arr[j][k]);
                }
            }
        }
        return finalChar.toString();
    }

    /**
     * METHOD 2: The Optimized Row-Bucket Approach (CHOSEN OPTION)
     * * ADVANTAGE: Blazing fast O(N) time and lean O(N) space.
     * We discard column tracking entirely and group characters straight into row buckets.
     */
    public static String convert2(String s, int numRows) {
        // Base Case: Return original string if zigzagging isn't possible
        if (numRows == 1 || s.length() <= numRows) {
            return s;
        }

        // ADVANTAGE: Instead of a full grid, we only allocate 'numRows' buckets.
        // Each bucket dynamically expands to hold only characters assigned to it.
        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int currentRow = 0;
        boolean movingDown = false; // Flag to control our bounce direction

        // Scan the input string exactly once -> O(N) time
        for (int i = 0; i < s.length(); i++) {
            // Drop the letter into the current row's dynamic bucket
            rows[currentRow].append(s.charAt(i));

            // BOUNCE LOGIC: When we hit the topmost row (0) or bottommost row (numRows - 1),
            // it means we struck a boundary wall. Flip the direction switch!
            if (currentRow == 0 || currentRow == numRows - 1) {
                movingDown = !movingDown; // Toggles between going down (true) and going up (false)
            }

            // Adjust our row tracking variable based on the active direction flag
            if (movingDown) {
                currentRow++; // Move one row lower
            } else {
                currentRow--; // Move one row higher
            }
        }

        // ADVANTAGE: Stitching the buckets together takes absolute minimal time 
        // because there are zero empty spaces or filler items to clean out.
        StringBuilder finalStr = new StringBuilder();
        for (StringBuilder st : rows) {
            finalStr.append(st);
        }

        return finalStr.toString();
    }

    // Main method to allow you to run and test it locally right away!
    public static void main(String[] args) {
        String testInput = "PAYPALISHIRING";
        int rows = 3;

        System.out.println("Method 1 Result: " + convert1(testInput, rows));
        System.out.println("Method 2 Result: " + convert2(testInput, rows));
    }
}