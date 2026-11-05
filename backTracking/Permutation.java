package backTracking;

/**
 * FIND ALL PERMUTATIONS OF A STRING (Using Recursion & Backtracking)
 *
 * 1. Permutation ka matlab hai given String ke characters ko
 *    different possible orders mein arrange karna.
 *
 * 2. Har character ko ek-ek baar select karke answer mein add karte hain.
 *
 * 3. Hum do Strings use karte hain:
 *
 *    - str: Isme remaining characters hote hain jinhe abhi select
 *      karna baaki hai.
 *
 *    - ans: Isme selected characters store hote hain.
 *
 * 4. CHOICE:
 *    - Remaining String ke har character ko select karne ka option hai.
 *    - Ek character select hone ke baad use ans mein add karte hain.
 *    - Selected character ko original remaining String se remove kar dete hain.
 *
 * 5. RECURSIVE CALL:
 *    - Updated ans aur remaining str ke saath function ko call karte hain.
 *    - Har recursive call mein ek character select hota hai.
 *    - Ye process tab tak repeat hota hai jab tak saare characters
 *      select nahi ho jaate.
 *
 * 6. BASE CASE:
 *    - Jab str.length() == 0 ho jaaye, iska matlab saare characters
 *      select ho chuke hain.
 *    - Ab complete permutation print karte hain.
 *    - Function se return kar jaate hain.
 *
 * 7. BACKTRACKING:
 *    - Ek choice complete hone ke baad function return karta hai.
 *    - Phir previous function next character select karke
 *      doosri permutation generate karta hai.
 *
 * EXAMPLE:
 *
 *    Input: "abc"
 *
 *    Possible permutations:
 *    abc, acb, bac, bca, cab, cba
 *
 *    Total permutations = n!
 *                       = 3!
 *                       = 3 * 2 * 1
 *                       = 6
 *
 * Time Complexity: O(n * n!) for generating and printing
 *                  all permutations with string construction.
 *
 * Space Complexity: O(n) recursion depth, excluding output storage.
 *
 * Note: This approach assumes all characters are distinct.
 */

public class Permutation {

    public static void findPermutation(String str,String ans){

        //base case
        if(str.length() == 0){
            System.out.println(ans);
            return ;
        }

        //kaam -> recursive cal
        for(int i=0;i<str.length();i++){
            char curr = str.charAt(i);
            String newStr = str.substring(0,i) + str.substring(i+1);
            findPermutation(newStr, ans+curr);
        }
    }
    public static void main(String[] args) {
        String str = "abc";
        findPermutation(str, "");
    }
}
