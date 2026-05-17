package BackTracking;


import java.util.ArrayList;
import java.util.Arrays;

public class Maze {
    //Page 67
    //the input should be (3,3)
    static int mazePlay(int r, int c){
        if (r==1 || c==1){
            //This is to mention that when the human reaches to last column or last row, then the upcoming route will be straight so take it as 1
            return 1;
        }
        //Kunal Method
        //int down = mazePlay(r-1,c);
        //int right=mazePlay(r,c-1);
        //return left + right;
        int count=0;
        count=count+mazePlay(r-1,c);
        count=count+mazePlay(r,c-1);
        return count;
    }
    //maze returning the path
    static void mazePath(String path,int r, int c) {
        if (r <= 1 && c <= 1) {
            System.out.println(path);
            return;
        }
        //the human goes down whn row>1
        if (r > 1){
            mazePath(path + "D", r - 1, c);
        }
        //the human goes right whn the column>1
        if (c > 1) {
            mazePath(path + "R", r, c - 1);
        }
    }
    //maze with diagonal option
    static void mazeDiagonal(String path,int r, int c) {
        if (r <= 1 && c <= 1) {
            System.out.println(path);
            return;
        }
        //the human goes down whn row>1
        if (r > 1){
            //"H" represents vertical
            mazeDiagonal(path + "H", r - 1, c);
        }
        if (r > 1 && c > 1){
            //"D" represents Diagonal
            mazeDiagonal(path + "D", r - 1, c-1);
        }
        //the human goes right whn the column>1
        if (c > 1) {
            //"V" represents Horizontal
            mazeDiagonal(path + "V", r, c - 1);
        }
    }
    //explain in the note pg 68
    static void mazePathObstacle(String path, boolean[][] maze, int r, int c) {
        // 1. BASE CASE: If current row 'r' and column 'c' are at the last cell (destination)
        // here we are going from (0,0)
        // the row is number of sub arrays in the maze as you can see in the input
        //the column is number of elements in the maze[0] array
        // c1 c2 c3
        //{{1, 1, 1} (maze[0])
        // {1, 0, 1} (maze[1])
        // {1, 1, 1} (maze[2]) the row is 3}
        if (r >= maze.length - 1 && c >= maze[0].length - 1) {
            System.out.println(path); // Print the path string accumulated so far
            return; // Exit this branch of recursion
        }

        // 2. OBSTACLE CHECK: If the current cell is marked 'false', it's a wall
        if (!maze[r][c]) {
            return; // Stop exploring this path and go back (backtrack)
        }

        // 3. MOVE DOWN: If there is a row below the current one, move down
        if (r < maze.length - 1) {
            // Add 'D' to the path and increment the row index
            mazePathObstacle(path + "D", maze, r + 1, c);
        }

        // 4. MOVE RIGHT: If there is a column to the right of the current one, move right
        if (c < maze[0].length - 1) {
            // Add 'R' to the path and increment the column index
            mazePathObstacle(path + "R", maze, r, c + 1);
        }
    }
    //Backtracking concept
    //Refer page number 69, 70 for detailed explanation
    // Backtracking: Exploring all possible directions and resetting state
    public static void allPath(String path, boolean[][] visited, int r, int c) {
        // 1. BASE CASE: Success! We reached the bottom-right corner 🏁
        if (r == visited.length - 1 && c == visited[0].length - 1) {
            System.out.println(path);
            return;
        }

        // 2. CHECK: If the current cell is already visited (false), stop here 🛑
        // This prevents us from going back to a cell we are already using in the current path.
        if (!visited[r][c]) {
            return;
        }

        // 3. STEP FORWARD: Mark the current cell as visited (set to false) 🚩
        // This is the "blocking" part of backtracking.
        visited[r][c] = false;

        // 4. RECURSION: Explore all 4 possible directions 🧭

        // Move Down
        if (r < visited.length - 1) {
            allPath(path + "D", visited, r + 1, c);
        }
        // Move Right
        if (c < visited[0].length - 1) {
            allPath(path + "R", visited, r, c + 1);
        }
        // Move Up
        if (r > 0) {
            allPath(path + "U", visited, r - 1, c);
        }
        // Move Left
        if (c > 0) {
            allPath(path + "L", visited, r, c - 1);
        }

        // 5. BACKTRACK: Mark the current cell as unvisited (reset to true) 🔄
        // This is the "cleanup" step. It allows other potential paths
        // (from different recursive branches) to use this cell again.
        //this is to revert the changes made my this recursion call. simply UNDOING
        visited[r][c] = true;
    }
    //It returns the path in matrix
    //We can see the flow of the output
    public static void allPathFlow(String path, boolean[][] visited, int r, int c,int[][] p, int step) {
        if (r == visited.length - 1 && c == visited[0].length - 1) {
            //thus adds the final step also in the p matrix
            p[r][c]=step;
            for(int[] arr:p){
                System.out.println(Arrays.toString(arr));
            }
            System.out.println(path);
            System.out.println();
            return;
        }
        if (!visited[r][c]) {
            return;
        }
        visited[r][c] = false;
        //says the flow of the output
        //places the step number in the field to represent in which step we'd reach the field
        //you can see the output
        p[r][c]=step;
        if (r < visited.length - 1) {
            allPathFlow(path + "D", visited, r + 1, c,p,step+1);
        }
        if (c < visited[0].length - 1) {
            allPathFlow(path + "R", visited, r, c + 1,p,step+1);
        }
        if (r > 0) {
            allPathFlow(path + "U", visited, r - 1, c,p,step+1);
        }
        if (c > 0) {
            allPathFlow(path + "L", visited, r, c - 1,p,step+1);
        }
        p[r][c]=0;
        visited[r][c] = true;

    }
    public static void main(String[] args) {
        //System.out.println(mazePlay(3,3));
        //mazeDiagonal("",3,3);
//        boolean[][] maze={
//                {true,true,true},
//                {true,false,true},
//                {true,true,true}
//        };
        //System.out.println(maze[0].length);
        //mazePathObstacle("", maze, 0,0);
//        boolean[][] visited={
//                {true,true,true},
//                {true,true,true},
//                {true,true,true}
//        };
//        allPath("", visited, 0,0);
        boolean[][] visitedFlow={
                {true,true,true},
                {true,true,true},
                {true,true,true}
        };
        int[][] arr=new int[visitedFlow.length][visitedFlow[0].length];
        allPathFlow("",visitedFlow,0,0,arr,1);

    }
}
