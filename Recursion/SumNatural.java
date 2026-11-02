package Recursion;

// print sum of n nautral number
// Sn = n + f(n-1);
// time complexity -> O(n);
//space complexity -> O(n) -> because on every call new variable is created


public class SumNatural {

    public static int sumN(int n){
        //base case
        if(n == 1){
            return 1;
        }

        // call
        int sNm1 = sumN(n-1);
        int Sn = n + sNm1;
        return Sn;
    }

    public static void main(String[] args) {
        int n=5;
        System.out.print(sumN(n));
    }
    
}
