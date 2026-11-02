package Recursion;
/**
 * Remove Duplicates from a String
 *
 * 1. The goal is to remove repeated characters from a string
 *    and keep only the first occurrence of each character.
 *
 * 2. The order of the characters must remain the same as in
 *    the original string.
 *
 * Example:
 *    Input:  "appnacollege"
 *    Output: "apncoleg"
 *
 * 3. Create a StringBuilder named newString to store the unique
 *    characters.
 *
 * 4. Create a boolean array of size 26 to track lowercase letters
 *    from 'a' to 'z'.
 *
 * 5. Traverse the string character by character.
 *
 * 6. For each character, calculate its index in the boolean array:
 *
 *    index = currentChar - 'a'
 *
 *    Example:
 *    If currentChar = 'c', then index = 'c' - 'a' = 2.
 *
 * 7. Check whether the character is already present in the map:
 *
 *    - If map[index] == true:
 *      The character has already appeared, so skip it.
 *
 *    - If map[index] == false:
 *      Append the character to newString and mark map[index] = true.
 *
 * 8. Continue until all characters have been processed.
 *
 * 9. Convert newString to a String using toString() and return it.
 *
 * Time Complexity: O(n), where n is the length of the string.
 * Space Complexity: O(1) for the fixed-size map, excluding output space.
 *
 * Note: This approach assumes the input contains only lowercase
 * English letters ('a' to 'z').
 */

public class RemoveDuplicates {
    public static void removeDuplicate(int indx,String str, StringBuilder newStr,boolean map[]){
        //base case
        if(indx == str.length()){
            System.out.println(newStr);
            return ;
        }
        //kaam
        char currChar = str.charAt(indx);
        if(map[currChar-'a'] == true){
            removeDuplicate(indx+1, str, newStr, map);
        }else{
            map[currChar-'a'] = true;
            newStr.append(currChar);
            removeDuplicate(indx+1, str, newStr, map);
        }
    }
    public static void main(String[] args) {
        String str = "appnacollege";
        StringBuilder newStr = new StringBuilder("");
        boolean map[] = new boolean[26];

        removeDuplicate(0, str, newStr, map);
    }
}
