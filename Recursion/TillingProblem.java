package Recursion;

/**
 * Tiling Problem
 *
 * 1. We are given a board of size 2 x n and tiles of size 2 x 1.
 *
 * 2. Our goal is to find the total number of ways to fill the entire
 *    board using these tiles without leaving any empty space.
 *
 * 3. A tile can be placed in two ways:
 *    - Vertically: The tile covers 2 rows and 1 column.
 *    - Horizontally: The tile covers 1 row and 2 columns.
 *
 * 4. We solve this problem using recursion by considering two choices:
 *
 *    Case 1: Place the first tile vertically.
 *    - One column is filled.
 *    - The remaining board has size 2 x (n - 1).
 *    - Number of ways = f(n - 1).
 *
 *    Case 2: Place two tiles horizontally, one above the other.
 *    - Two columns are filled.
 *    - The remaining board has size 2 x (n - 2).
 *    - Number of ways = f(n - 2).
 *
 * 5. Add both cases to get the total number of ways:
 *
 *    f(n) = f(n - 1) + f(n - 2)
 *
 * 6. Base Cases:
 *    - If n == 0, return 1 because there is one way to fill
 *      an empty board: use no tiles.
 *    - If n == 1, return 1 because only one vertical tile can fit.
 *
 * Example:
 *    For n = 3, the board size is 2 x 3.
 *
 *    f(3) = f(2) + f(1)
 *         = 2 + 1
 *         = 3 ways.
 *
 * Time Complexity of the simple recursive approach: O(2^n).
 */

public class TillingProblem {

    public static int tillingProb(int n){
        //base case
        if(n == 0 || n==1){
            return 1;
        }
        
        //kaam
        //vertical ways
        int fnm1 = tillingProb(n-1);

        //horizontal ways
        int fnm2 = tillingProb(n-2);

        return fnm1+fnm2;
    }
    public static void main(String[] args) {
        System.out.print(tillingProb(4));
        
    }
    
}
