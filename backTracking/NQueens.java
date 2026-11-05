package backTracking;
/**
 * N-QUEENS PROBLEM (ROW-WISE BACKTRACKING)
 *
 * 1. PROBLEM STATEMENT:
 *    - We are given an N x N chessboard and N queens.
 *    - We have to place all N queens on the chessboard.
 *    - No two queens should be able to attack each other.
 *
 * 2. QUEEN MOVEMENT:
 *    A Queen can attack in three directions:
 *    - Horizontally (Left and Right)
 *    - Vertically (Up and Down)
 *    - Diagonally (Both directions)
 *
 * 3. APPROACH:
 *    - We will place queens row by row using recursion.
 *    - Every row must contain exactly one queen.
 *    - For each row, try placing a queen in every column.
 *    - Before placing a queen, check whether that position is safe.
 *
 * 4. isSafe() FUNCTION:
 *    - This function checks whether we can safely place a queen
 *      at the given row and column.
 *
 *    - We check only THREE directions:
 *
 *    a) VERTICAL UP:
 *       - Start checking from row - 1.
 *       - Keep the column fixed.
 *       - Move upward until row becomes 0.
 *       - If any cell contains 'Q', return false.
 *
 *    b) DIAGONAL LEFT UP:
 *       - Start from (row - 1, col - 1).
 *       - Decrease both row and column.
 *       - If any cell contains 'Q', return false.
 *
 *    c) DIAGONAL RIGHT UP:
 *       - Start from (row - 1, col + 1).
 *       - Decrease row and increase column.
 *       - Stop when we reach the top or the right boundary.
 *       - If any cell contains 'Q', return false.
 *
 *    - If no queen is found in any of these three directions,
 *      return true because the position is safe.
 *
 *    WHY DO WE CHECK ONLY UPWARD DIRECTIONS?
 *    - Because we are placing queens row by row, from top to bottom.
 *    - All previously placed queens are in the upper rows.
 *    - Lower rows are still empty.
 *    - We also don't need to check horizontally because we place
 *      only one queen in each row.
 *
 * 5. PLACE QUEEN (queens() FUNCTION):
 *    - Start with row = 0.
 *    - Use a for loop to try every column in the current row.
 *    - Call isSafe() before placing a queen.
 *    - If isSafe() returns true:
 *        1. Place the queen ('Q') at chessboard[row][col].
 *        2. Call queens(chessboard, row + 1) to solve the next row.
 *        3. After the recursive call returns, remove the queen
 *           by setting chessboard[row][col] = 'x'.
 *
 * 6. RECURSION:
 *    - Every recursive call handles the next row.
 *    - The current function waits while the next row is being solved.
 *    - When the recursive call returns, the current function
 *      continues with its next column.
 *
 * 7. BACKTRACKING:
 *    - Suppose we place a queen in the current row.
 *    - But in the next row, no safe position is available.
 *    - The recursive call returns.
 *    - We remove the previously placed queen.
 *    - Then we try another column in the current row.
 *
 *    BACKTRACKING = CHOOSE + EXPLORE + UNDO
 *
 *    - CHOOSE: Place the queen.
 *    - EXPLORE: Recursively solve the next row.
 *    - UNDO: Remove the queen and try another position.
 *
 * 8. BASE CASE:
 *    - When row == chessboard.length:
 *    - It means we have successfully placed N queens,
 *      one in each row.
 *    - Print the board and return.
 *
 * 9. FINAL RESULT:
 *    - Continue trying all safe positions.
 *    - Print every valid arrangement found.
 *    - For N = 4, there are 2 valid solutions.
 */

// time complexity - O(n!) 

public class NQueens {
// checking is queen safe so that we can place 
    public static boolean isSafe(char chessboard[][],int row,int col){
        // vertical up direction
        for(int i = row-1; i>=0; i--){
            if(chessboard[i][col] == 'Q'){
                return false;
            }
        }

        //digonal left up direction
        for(int i = row-1, j=col-1; i>=0 && j>=0; i--,j--){
            if(chessboard[i][j] == 'Q'){
                return false;
            }
        }
        //digonal right up direction
        for(int i = row-1,j=col+1; i>=0 && j<chessboard.length; i--,j++){
            if(chessboard[i][j] == 'Q'){
                return false;
            }
        }
        return true;
    }

    public static void queens(char chessboard[][],int row){
        //base case 
        if(row == chessboard.length){
            printBoard(chessboard);
            return ;
        }

        //for each row, cols me q ko bitha rahe hn
        for(int j=0;j<chessboard.length;j++){
            // if its true then place queen
            if(isSafe(chessboard,row,j)){
                chessboard[row][j] = 'Q';
                queens(chessboard, row+1);
                chessboard[row][j]='x';
            }
        }
    }

    // print board
    public static void printBoard(char chessboard[][]){
        System.out.println("---------------chessboard------------");
        for(int i = 0; i<chessboard.length;i++){
            for(int j=0;j<chessboard.length;j++){
                System.out.print(chessboard[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        
        int n = 4;
        char chessboard[][] = new char[n][n];
        // initialize kr raha hun
        for(int i = 0;i<n;i++){
            for(int j=0;j<n;j++){
                chessboard[i][j] = 'x';
            }
        }

        //calling my queens 
        queens(chessboard, 0);
    }
}
