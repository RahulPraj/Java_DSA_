package Recursion;

// find factorial of n
// time complexity -> O(n);
//space complexity -> O(n) -> because on every call new variable is created


public class Factorial {

    public static int printFactorial(int n){
        // base case
        if(n==0){
            return 1;
        }
        //call
        int fNm1 = printFactorial(n-1);
        // work
        int fn = n * fNm1;
        return fn; 
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(printFactorial(n));
    }
}
