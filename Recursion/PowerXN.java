package Recursion;

/**
 * Calculate x^n in O(log n) Time Complexity
 *
 * 1. The goal is to calculate x raised to the power n (x^n)
 *    using an optimized approach.
 *
 * 2. Instead of multiplying x by itself n times, we divide the
 *    exponent by 2 in every recursive call.
 *
 * 3. Base Case:
 *    - If n == 0, return 1 because x^0 = 1.
 *
 * 4. If n is even:
 *    - x^n = x^(n/2) * x^(n/2)
 *    - Example: 2^10 = 2^5 * 2^5
 *
 * 5. If n is odd:
 *    - x^n = x * x^(n/2) * x^(n/2)
 *    - Example: 2^5 = 2 * 2^2 * 2^2
 *    - In integer division, 5 / 2 = 2.
 *
 * 6. Calculate x^(n/2) only once and store the result in a variable.
 *    Then multiply the result by itself to avoid repeated calls.
 *
 * 7. Repeat the process until the base case is reached.
 *
 * 8. Since the exponent is divided by 2 in every recursive call,
 *    the number of calls is proportional to log2(n).
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(log n) due to the recursive call stack.
 */
public class PowerXN {

    public static int powerOfXN(int x,int n){
        // base case
        if(n == 0){
            return x;
        }
        //call
        int pXnM1 = powerOfXN(x, n-1);
        // return 
        return x * pXnM1;
    }

    //optimized approach
    public static int optimizedPower(int x, int n){
        //base case
        if(n == 0){
            return 1;
        }

        //call
        int halfPow = optimizedPower(x, n/2);
        int halfPowSq = halfPow * halfPow;

        // work
        // odd
        if(n % 2 != 0){
            return x*halfPowSq;
        }

        return halfPowSq;
    }
   public static void main(String[] args) {
    int n = 4;
    int x = 2;
    // System.out.print(powerOfXN(x, n));
    System.out.print(optimizedPower(x, n));
   } 
}
