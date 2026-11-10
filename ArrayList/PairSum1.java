package ArrayList;

/**
 * PAIR SUM - 1 (TWO POINTER APPROACH)
 *
 * 1. APPROACH:
 *    - The ArrayList must be SORTED in ascending order.
 *    - Instead of checking every possible pair,
 *      we use two pointers.
 *
 *    - Initialize two pointers:
 *
 *        lp = 0;                 // Left Pointer (first element)
 *        rp = list.size() - 1;   // Right Pointer (last element)
 *
 *    - Both pointers start from opposite ends.
 *
 * 2. CHECK THE SUM:
 *    - Run a while loop until lp < rp.
 *    - Add the elements at both pointer positions.
 *
 *        sum = list.get(lp) + list.get(rp);
 *
 * 3. THREE POSSIBLE CASES:
 *
 *    CASE 1: sum == target
 *       - We found the required pair.
 *       - Return true.
 *
 *    CASE 2: sum < target
 *       - The sum is smaller than the target.
 *       - Since the list is sorted, move the left pointer
 *         one step forward to get a bigger value.
 *
 *           lp++;
 *
 *    CASE 3: sum > target
 *       - The sum is greater than the target.
 *       - Move the right pointer one step backward
 *         to get a smaller value.
 *
 *           rp--;
 *
 * 4. LOOP CONDITION:
 *
 *       while (lp < rp)
 *
 *    - Continue until both pointers meet or cross.
 *    - We use lp < rp because we need two different elements.
 *
 * 5. IF NO PAIR IS FOUND:
 *    - If the loop finishes without finding the target sum,
 *      return false.
 *
 * 6. EXAMPLE:
 *
 *    list = [1, 2, 3, 4, 5, 6]
 *    target = 5
 *
 *    Initially:
 *       lp = 0  -> value = 1
 *       rp = 5  -> value = 6
 *
 *       sum = 1 + 6 = 7
 *       7 > 5, so rp--
 *
 *    Now:
 *       lp = 0  -> value = 1
 *       rp = 4  -> value = 5
 *
 *       sum = 1 + 5 = 6
 *       6 > 5, so rp--
 *
 *    Now:
 *       lp = 0  -> value = 1
 *       rp = 3  -> value = 4
 *
 *       sum = 1 + 4 = 5
 *       5 == target, so return true.
 *
 * 7. COMPLEXITY:
 *    - Time Complexity: O(N)
 *      Because both pointers move towards each other.
 *      Each pointer moves at most N times.
 *
 *    - Space Complexity: O(1)
 *      Because we use only a few extra variables.
 *
 * 8. IMPORTANT:
 *    - This approach works because the ArrayList is sorted.
 *    - For an unsorted ArrayList, sort it first or use
 *      another approach.
 */

import java.util.ArrayList;

public class PairSum1 {
    // brute force -> O(n^2)
    // public static boolean pairSum1(ArrayList<Integer> list,int target){
        
    //     for(int i =0; i<list.size();i++){
    //         for(int j=i+1;j<list.size();j++){
    //             if(list.get(i) + list.get(j)==target){
    //                 return true;
    //             }
    //         }
    //     }
    //     return false;

    // }

    // optimized approach -> O(n)
    public static boolean pairSum1(ArrayList<Integer> list,int target){
        
       int lp = 0;
       int rp = list.size()-1;

       while(lp != rp){
        //calculate krna hai
        if(list.get(lp)+list.get(rp) == target){
            return true;
        }
        //update my pointer
        if(list.get(lp)+list.get(rp) < target){
            lp++;
        }else{
            rp--;
        }
       }
       return false;
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        int target = 6;
        System.out.println(pairSum1(list, target));
    }
}
