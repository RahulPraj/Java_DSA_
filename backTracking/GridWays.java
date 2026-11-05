package backTracking;
/**
 * GRID WAYS - COUNT TOTAL PATHS
 *
 * 1. PROBLEM STATEMENT:
 *    - We are given an N x M grid.
 *    - We have to find the total number of ways to reach
 *      from the starting cell (0,0) to the destination cell
 *      (N-1, M-1).
 *
 * 2. ALLOWED MOVES:
 *    We can move in only TWO directions:
 *
 *    a) RIGHT:
 *       - Move to the next column.
 *       - Current position (row, col)
 *       - New position     (row, col + 1)
 *
 *    b) DOWN:
 *       - Move to the next row.
 *       - Current position (row, col)
 *       - New position     (row + 1, col)
 *
 *    - We cannot move LEFT or UP.
 *
 * 3. APPROACH - RECURSION:
 *    - Start from position (0,0).
 *    - From every cell, we have two possible choices:
 *        1. Move DOWN.
 *        2. Move RIGHT.
 *
 *    - Recursively calculate the number of ways
 *      for both choices.
 *
 * 4. RECURSIVE FORMULA:
 *
 *    f(row, col) = f(row + 1, col) + f(row, col + 1)
 *
 *    Where:
 *    - f(row + 1, col) = Number of ways by moving DOWN.
 *    - f(row, col + 1) = Number of ways by moving RIGHT.
 *
 *    - We ADD both results because we want to count
 *      all possible paths from both choices.
 *
 * 5. BASE CASES:
 *
 *    a) DESTINATION CONDITION:
 *       - If row == N-1 AND col == M-1,
 *         we have successfully reached the destination.
 *       - Return 1 because we found one valid path.
 *
 *    b) OUT OF BOUNDS CONDITION:
 *       - If row == N OR col == M,
 *         we have moved outside the grid.
 *       - This path is invalid.
 *       - Return 0 because it does not contribute
 *         to the total number of valid paths.
 *
 * 6. RECURSIVE CALLS:
 *    - First, call recursion for DOWN:
 *        countWays(row + 1, col)
 *
 *    - Then, call recursion for RIGHT:
 *        countWays(row, col + 1)
 *
 *    - Add both returned values to get the total ways.
 *
 * 7. EXAMPLE:
 *    For a 2 x 2 grid, we have two possible paths:
 *
 *       Path 1: RIGHT -> DOWN
 *       Path 2: DOWN  -> RIGHT
 *
 *    Total number of ways = 1 + 1 = 2
 *
 * 8. FINAL GOAL:
 *    - Count all possible valid paths from (0,0)
 *      to (N-1,M-1), moving only RIGHT or DOWN.
 */

//time complexity -> it worst TC - O(2^n+m)

public class GridWays {

    public static int gridNumWays(int i,int j,int n,int m){

        //base case
        if(i==n-1 && j==m-1){
            return 1;
        }else if(i == n || j == n){
            return 0;
        }

        // ways calling for each cell
        // for down direction
       int w1 = gridNumWays(i+1, j, n, m);
        //for right direction
      int w2=  gridNumWays(i, j+1, n, m);
      return w1+w2;

        
    }
    public static void main(String[] args) {
        int n = 3;
        int m = 3;
        System.out.println("number of ways="+ gridNumWays(0, 0, n, m));

    }
}
