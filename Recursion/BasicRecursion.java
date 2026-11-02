package Recursion;

/**
 * Recursion
 *
 * 1. Recursion is a technique in which a function calls itself
 *    to solve a smaller version of the same problem.
 *
 ** Steps to perform recursion
** 1. Base Case:
 *    - The condition that stops the recursion.
 *    - It prevents the function from calling itself infinitely.
 *
 * 2. Kaam (Work):
 *    - The task or operation we want to perform in each function call.
 *    - For example, printing a number or calculating a sum.
 *
 * 3. Recursive Call (f(n - 1)):
 *    - The function calls itself to solve a smaller version
 *      of the same problem.
 *    - The input changes in each call to move towards the base case.
 *
 * Example:
 *
 * public static void printNumbers(int n) {
 *
 *     // 1. Base Case
 *     if (n == 0) {
 *         return;
 *     }
 *
 *     // 2. Kaam (Work)
 *     System.out.println(n);
 *
 *     // 3. Recursive Call
 *     printNumbers(n - 1);
 * }
 *
 * Remember:
 * Base Case -> Kaam -> Recursive Call
 */

public class BasicRecursion {

    
// print n number in decreasing order
    public static void printDec(int n){
        // 1.base case
        if(n == 1){
            System.out.print(n+" ");
            return ;
        }
        // 2.kam
        System.out.print(n+" ");
        // 3.recursive call
        printDec(n-1);
    }
   

// print n number in Increasing  1 to n
public  static void printInc(int n){
     // 1.base case
        if(n == 1){
            System.out.print(n+" ");
            return ;
        }
        // 3.recursive call
        printInc(n-1);

        // 2.kam
        System.out.print(n+" ");
        
}
    public static void main(String[] args) {
        int n = 10;
        // printDec(n);
        printInc(n);
    }
}
