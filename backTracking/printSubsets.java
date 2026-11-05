package backTracking;

/**
 * Find All Subsets of a String (Using Recursion & Backtracking)
 *
 * 1. The goal is to generate all possible subsets of a given string.
 *
 * 2. A subset is created by either including or excluding each character.
 *
 * 3. For every character, we have two choices:
 *
 *    Choice 1: YES (Include the current character)
 *    - Add the current character to the answer (ans).
 *    - Move to the next index using i + 1.
 *
 *    Choice 2: NO (Exclude the current character)
 *    - Do not add the current character to the answer.
 *    - Move to the next index using i + 1.
 *
 * 4. BASE CASE:
 *    - When i == str.length(), it means all characters have been processed.
 *    - Print the current answer (ans).
 *    - Return from the function.
 *
 * 5. RECURSIVE CALLS:
 *    - First call: Include the current character.
 *    - Second call: Exclude the current character.
 *    - Both calls explore different possibilities.
 *
 * 6. Continue this process until all possible subsets are generated.
 *
 * Example:
 *    Input: "abc"
 *
 *    Output:
 *    abc
 *    ab
 *    ac
 *    a
 *    bc
 *    b
 *    c
 *    ""  (Empty subset)
 *
 * 7. The empty subset is also counted because we can exclude
 *    every character.
 *
 * 8. Total number of subsets = 2^n,
 *    where n is the length of the string.
 *
 * Time Complexity: O(2^n) recursive calls.
 * Space Complexity: O(n) for the recursion stack.
 *
 * IMPORTANT:
 *    Every character has two choices:
 *    YES (Include) or NO (Exclude).
 */

public class printSubsets {
    public static void subsets(String str, String ans,int i){
        //base case
        if(i == str.length()){
            if(ans.length() == 0){
                System.out.println("null");
            }else{
                System.out.println(ans);
            }
            return ;
        }

        //recusive call
        //choice
        //yes
        subsets(str, ans+str.charAt(i), i+1);

        // no
        subsets(str, ans, i+1);
    }
    public static void main(String[] args) {
        String str = "abc";
        subsets(str, "", 0);

    }
}
