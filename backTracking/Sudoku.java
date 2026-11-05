package backTracking;

/**
 * SUDOKU - BACKTRACKING
 *
 * 1. PROBLEM STATEMENT:
 *    - We are given a 9 x 9 Sudoku board.
 *    - We have to fill all empty cells with numbers from 1 to 9.
 *    - We must follow Sudoku rules.
 *
 * 2. SUDOKU RULES:
 *    - Same number should not repeat in the same row.
 *    - Same number should not repeat in the same column.
 *    - Same number should not repeat in the same 3 x 3 grid.
 *
 * 3. APPROACH:
 *    - Find an empty cell in the Sudoku board (value = 0).
 *    - Try placing numbers from 1 to 9 in that cell.
 *    - Before placing a number, call isSafe() to check
 *      whether that number can be placed there.
 *
 * 4. isSafe(sudoku, row, col, digit) FUNCTION:
 *    - This function checks whether a given digit can be
 *      safely placed at the specified row and column.
 *
 *    a) CHECK SAME COLUMN:
 *       - Run a loop from row 0 to 8.
 *       - Keep the column fixed.
 *       - Check whether sudoku[i][col] == digit.
 *       - If the digit already exists in that column,
 *         return false.
 *
 *    b) CHECK SAME ROW:
 *       - Run a loop from column 0 to 8.
 *       - Keep the row fixed.
 *       - Check whether sudoku[row][j] == digit.
 *       - If the digit already exists in that row,
 *         return false.
 *
 *    c) CHECK SAME 3 x 3 GRID:
 *       - Every Sudoku board has nine 3 x 3 grids.
 *       - First, calculate the starting row and starting
 *         column of the 3 x 3 grid containing our cell.
 *
 *         Starting Row (sr) = (row / 3) * 3
 *         Starting Col (sc) = (col / 3) * 3
 *
 *       - WHY DO WE USE THIS FORMULA?
 *         - row / 3 tells us which group of 3 rows
 *           contains our current cell.
 *         - col / 3 tells us which group of 3 columns
 *           contains our current cell.
 *         - Multiplying by 3 gives the starting index
 *           of that 3 x 3 grid.
 *
 *       - Now check all 9 cells inside that 3 x 3 grid:
 *
 *         for (int i = sr; i < sr + 3; i++)
 *             for (int j = sc; j < sc + 3; j++)
 *
 *       - Check whether sudoku[i][j] == digit.
 *       - If the digit already exists in that grid,
 *         return false.
 *
 *    - If the digit is not found in the same row,
 *      column, or 3 x 3 grid, return true.
 *
 * 5. PLACE THE NUMBER:
 *    - If isSafe() returns true:
 *        1. Place the digit in the empty cell.
 *        2. Recursively call the Sudoku function to solve
 *           the remaining empty cells.
 *        3. If the recursive call returns true,
 *           the Sudoku is solved. Return true.
 *
 * 6. BACKTRACKING:
 *    - Sometimes, a digit may be safe at the current position,
 *      but it may create a problem in the next cells.
 *    - If the recursive call returns false:
 *        1. Remove the previously placed digit.
 *        2. Make the cell empty again (set it to 0).
 *        3. Try the next digit from 1 to 9.
 *
 *    BACKTRACKING = PLACE + EXPLORE + UNDO
 *
 * 7. BASE CASE:
 *    - If there are no empty cells left,
 *      it means the entire Sudoku is solved.
 *    - Return true.
 *
 * 8. FINAL RESULT:
 *    - If a valid arrangement is found, return true.
 *    - If no digit works for an empty cell,
 *      return false and go back to the previous cell.
 */

public class Sudoku {

    // Check whether it is safe to place a digit
    public static boolean isSafe(int sudoku[][], int row, int col, int digit) {

        // Check same column
        for(int i = 0; i < 9; i++) {
            if(sudoku[i][col] == digit) {
                return false;
            }
        }

        // Check same row
        for(int j = 0; j < 9; j++) {
            if(sudoku[row][j] == digit) {
                return false;
            }
        }

        // Calculate starting row and column of 3x3 grid
        int sr = (row / 3) * 3;
        int sc = (col / 3) * 3;

        // Check the 3x3 grid
        for(int i = sr; i < sr + 3; i++) {
            for(int j = sc; j < sc + 3; j++) {

                if(sudoku[i][j] == digit) {
                    return false;
                }
            }
        }

        return true;
    }

    // Sudoku solver using recursion and backtracking
    public static boolean sudokuSolver(int sudoku[][], int row, int col) {

        // Base case: All 9 rows are completed
        if(row == 9) {
            return true;
        }

        // Calculate next cell position
        int nextRow = row;
        int nextCol = col + 1;

        // If current row is completed, move to next row
        if(col + 1 == 9) {
            nextRow = row + 1;
            nextCol = 0;
        }

        // If cell already contains a number, skip it
        if(sudoku[row][col] != 0) {
            return sudokuSolver(sudoku, nextRow, nextCol);
        }

        // Try digits from 1 to 9
        for(int digit = 1; digit <= 9; digit++) {

            // Check whether digit can be placed safely
            if(isSafe(sudoku, row, col, digit)) {

                // Place digit
                sudoku[row][col] = digit;

                // Recursively solve the next cell
                if(sudokuSolver(sudoku, nextRow, nextCol)) {
                    return true;
                }

                // Backtracking: Remove digit and try another
                sudoku[row][col] = 0;
            }
        }

        // No digit works at this position
        return false;
    }

    // Print Sudoku board
    public static void printSudoku(int sudoku[][]) {

        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                System.out.print(sudoku[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        // 0 represents an empty cell
        int sudoku[][] = {
            {0, 0, 8, 0, 0, 0, 0, 0, 0},
            {4, 9, 0, 1, 5, 7, 0, 0, 2},
            {0, 0, 3, 0, 0, 4, 1, 9, 0},

            {1, 8, 5, 0, 6, 0, 0, 2, 0},
            {0, 0, 0, 0, 2, 0, 0, 6, 0},
            {9, 6, 0, 4, 0, 5, 3, 0, 0},

            {0, 3, 0, 0, 7, 2, 0, 0, 4},
            {0, 4, 9, 0, 3, 0, 0, 5, 7},
            {8, 2, 7, 0, 0, 9, 0, 1, 3}
        };

        if(sudokuSolver(sudoku, 0, 0)) {
            System.out.println("Solution exists");
            printSudoku(sudoku);
        } else {
            System.out.println("Solution does not exist");
        }
    }
}
