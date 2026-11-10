package ArrayList;

import java.util.ArrayList;

/**
 * MULTI-DIMENSIONAL ARRAYLIST (2D ARRAYLIST)
 *
 * 1. WHAT IS A 2D ARRAYLIST?
 *    - A 2D ArrayList is an ArrayList that stores other ArrayLists.
 *    - In simple words, it is an ArrayList inside another ArrayList.
 *    - Each inner ArrayList works like a separate row or table.
 *
 * 2. DECLARATION:
 *
 *    ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
 *
 *    - The outer ArrayList is called mainList.
 *    - It stores multiple inner ArrayLists.
 *    - Each inner ArrayList stores Integer values.
 *    - We use Integer instead of int because ArrayList
 *      cannot store primitive data types directly.
 *
 * 3. CREATING AN INNER ARRAYLIST:
 *
 *    ArrayList<Integer> list1 = new ArrayList<>();
 *
 *    - Create a normal ArrayList to store integer values.
 *    - Add elements to this inner ArrayList.
 *
 * 4. ADDING INNER ARRAYLIST TO MAINLIST:
 *
 *    mainList.add(list1);
 *
 *    - This adds the complete inner ArrayList to the outer
 *      ArrayList (mainList).
 *    - We can add multiple inner ArrayLists in the same way.
 *
 * 5. EXAMPLE:
 *
 *    list1 = [1, 2, 3, 4, 5]       // 1st table
 *    list2 = [2, 4, 6, 8, 10]      // 2nd table
 *    list3 = [3, 6, 9, 12, 15]     // 3rd table
 *
 *    mainList = [
 *        [1, 2, 3, 4, 5],
 *        [2, 4, 6, 8, 10],
 *        [3, 6, 9, 12, 15]
 *    ]
 *
 * 6. IMPORTANT POINTS:
 *    - Outer ArrayList stores inner ArrayLists.
 *    - Inner ArrayLists store actual integer elements.
 *    - We can add multiple rows dynamically.
 *    - Each inner ArrayList can have a different size.
 *
 *    mainList.get(0)       -> Returns the first inner ArrayList.
 *    mainList.get(0).get(2) -> Returns the 3rd element of the 1st list.
 *
 *    Remember:
 *    mainList = Outer ArrayList
 *    list1, list2, list3 = Inner ArrayLists
 */

public class MultiArrayList {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();

        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> list3 = new ArrayList<>();

        for(int i=1; i<=5;i++){
            list.add(i*1);
            list2.add(i*2);
            list3.add(i*3);
        }

        // add in mainlist
        mainList.add(list);
        mainList.add(list2);
        mainList.add(list3);

        System.out.println(mainList);

        // print all the list values
        for(int i=0;i<mainList.size();i++){
            ArrayList<Integer> currList = mainList.get(i);
            for(int j=0;j<currList.size();j++){
                System.out.print(currList.get(j) + " ");
            }
            System.out.println();;
        }
    }
    
}
