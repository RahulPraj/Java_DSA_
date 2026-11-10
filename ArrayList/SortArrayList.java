package ArrayList;

import java.util.ArrayList;

/**
 * SORTING AN ARRAYLIST:
 *
 * - Java provides an inbuilt utility class called `Collections`
 *   to perform operations on collections like ArrayList.
 *
 * - We can use `Collections.sort()` to sort an ArrayList.
 *
 * - By default, it sorts elements in ASCENDING order
 *   (Smallest to Largest).
 *
 * - To sort in DESCENDING order, we can use
 *   `Collections.reverseOrder()`.
 *
 * - `reverseOrder()` returns a Comparator that defines
 *   the reverse of the natural sorting order.
 *
 * Example:
 *   Before sorting: [5, 2, 8, 1, 3]
 *
 *   Ascending:      [1, 2, 3, 5, 8]
 *   Descending:     [8, 5, 3, 2, 1]
 *
 * Syntax:
 *   Collections.sort(listName); 
 *   Collections.sort(listName, Collections.reverseOrder());
 */

import java.util.*;

public class SortArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(2);
        list.add(4);
        list.add(9);
        list.add(8);

        System.out.println(list);
        // sorting list in ascending order
        Collections.sort(list);
        System.out.println(list);

        // sorting in descending order
        Collections.sort(list, Collections.reverseOrder());
        System.out.println(list);
    }
}
