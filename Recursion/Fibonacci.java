package Recursion;
/**
 * Print the Nth Fibonacci Number
 *
 * 1. The Fibonacci series is a sequence in which each number
 *    is the sum of the previous two numbers.
 *
 * 2. Fibonacci Series:
 *    0, 1, 1, 2, 3, 5, 8, 13, 21, ...
 *
 * 3. Base Cases:
 *    - fib(0) = 0
 *    - fib(1) = 1
 *
 * 4. Recursive Formula:
 *    fib(n) = fib(n - 1) + fib(n - 2)
 *
 * 5. To find the Nth Fibonacci number, add the previous two
 *    Fibonacci numbers.
 *
 * 6. In recursion, the function calls itself to calculate
 *    the smaller Fibonacci numbers until it reaches a base case.
 *
 * Example:
 *    fib(4) = fib(3) + fib(2)
 *           = 2 + 1
 *           = 3
 *
 *    Therefore, the 4th Fibonacci number is 3.
 *
 * Time Complexity of the simple recursive approach: O(2^n)
 * Space Complexity: O(n) due to the recursion call stack.
 */

public class Fibonacci {

    public static int fibNum(int n){
        // base case
        if(n==0 || n==1){
            return n;
        }
        
        // call
        int fibNM1 = fibNum(n-1);
        int fibNM2 = fibNum(n-2);
        int fibN = fibNM1 + fibNM2;
        return fibN;
    }
    public static void main(String[] args) {
        int n = 4;
        System.out.print(fibNum(n));
    }
}
