package Recursion;

/**
 * Binary Strings Problem
 *
 * 1. The goal is to print all binary strings of length N that do not
 *    contain consecutive ones ("11").
 *
 * 2. A binary string contains only two characters: 0 and 1.
 *
 *    Example for N = 3:
 *    000, 001, 010, 100, 101
 *
 * 3. Base Case:
 *    - When n == 0, no more places are left to fill.
 *    - Print the generated string and return.
 *
 * 4. Kaam (Choices):
 *    - At each position, we can always place 0.
 *    - We can place 1 only if the previous character is not 1.
 *
 * 5. Recursive Calls:
 *
 *    Case 1: Place 0
 *    - Reduce the remaining places by 1.
 *    - Update lastPlace = 0.
 *    - Continue generating the remaining string.
 *
 *    Case 2: Place 1
 *    - Only execute this case if lastPlace == 0.
 *    - Reduce the remaining places by 1.
 *    - Update lastPlace = 1.
 *    - Continue generating the remaining string.
 *
 * 6. The lastPlace variable stores the previous character:
 *    - lastPlace == 0: We can place either 0 or 1.
 *    - lastPlace == 1: We can place only 0.
 *
 * 7. This rule prevents two consecutive ones ("11") from appearing.
 *
 * Example:
 *    For N = 3:
 *
 *    000
 *    001
 *    010
 *    100
 *    101
 *
 * Important:
 *    We use recursion to explore all valid choices and skip any choice
 *    that would create consecutive ones.
 */

public class PrintBinString {

    public static void  printBinary(int n, int lastPlace, String str){
        //base case
        if(n == 0){
            System.out.println(str);
            return;
        }

        printBinary(n-1, 0, str+"0");
        if(lastPlace == 0){
            printBinary(n-1, 1, str+"1");
        }
    }
    
    public static void main(String[] args) {
        printBinary(3, 0, "");
    }
}
