package Recursion;

/**
 * Friends Pairing Problem
 *
 * 1. We are given n friends. Each friend can either remain single
 *    or pair up with exactly one other friend.
 *
 * 2. Each friend can be paired only once. Our goal is to find the
 *    total number of possible ways in which all friends can remain
 *    single or form pairs.
 *
 * 3. We solve this problem using recursion by considering two choices
 *    for the first friend.
 *
 *    Case 1: The friend remains SINGLE.
 *    - One friend is settled, so n - 1 friends remain.
 *    - Number of ways = f(n - 1).
 *
 *    Case 2: The friend forms a PAIR.
 *    - The friend can pair with any one of the remaining n - 1 friends.
 *    - After forming the pair, n - 2 friends remain.
 *    - Number of ways = (n - 1) * f(n - 2).
 *
 * 4. Add both cases to calculate the total number of ways:
 *
 *    f(n) = f(n - 1) + (n - 1) * f(n - 2)
 *
 * 5. Base Cases:
 *    - If n == 1, return 1 because the only friend remains single.
 *    - If n == 2, return 2:
 *        1. Both friends remain single.
 *        2. Both friends form a pair.
 *
 * Example:
 *    For n = 3:
 *
 *    f(3) = f(2) + (3 - 1) * f(1)
 *         = 2 + 2 * 1
 *         = 4 ways.
 *
 *    The four ways are:
 *        1. A, B, C     (all single)
 *        2. (A, B), C   (A and B pair up)
 *        3. (A, C), B   (A and C pair up)
 *        4. (B, C), A   (B and C pair up)
 *
 * Time Complexity: O(2^n) for the basic recursive approach.
 * Space Complexity: O(n) due to the recursion call stack.
 */

public class FriendsPairing {
    public static int pairingFriends(int n){
        //base case
        if(n==1||n==2){
            return n;
        }
        //kaam
        //single 
        // int fnm1 = pairingFriends(n-1);

        // // pair
        // int fnm2 = pairingFriends(n-2);
        // int pairWays = (n-1) * fnm2;

        // int totalWays = fnm1 + pairWays;
        // return totalWays;

        //short
        return pairingFriends(n-1) + (n-1) * pairingFriends(n-2);

    }
    public static void main(String[] args) {
        int n =5;
        System.out.print(pairingFriends(n));
    }
}
