package ArrayList;

import java.util.ArrayList;

/**
 * CONTAINER WITH MOST WATER - BRUTE FORCE APPROACH
 *
 * 1. PROBLEM STATEMENT:
 *    - We are given an array of heights.
 *    - Each array element represents the height of a vertical line.
 *    - We have to choose any TWO lines to form a container.
 *    - Find the maximum amount of water that the container can hold.
 *
 * 2. APPROACH - BRUTE FORCE:
 *    - Use two for loops to check every possible pair of lines.
 *    - First loop selects the first line (i).
 *    - Second loop selects the second line (j).
 *    - Calculate the water stored between these two lines.
 *
 * 3. CALCULATE WATER:
 *
 *    a) HEIGHT:
 *       - Water height depends on the shorter line.
 *       - So, take the minimum height of both lines.
 *
 *       height = Math.min(height[i], height[j]);
 *
 *    b) WIDTH:
 *       - Width is the distance between the two lines.
 *
 *       width = j - i;
 *
 *    c) CURRENT WATER:
 *       - Water stored = height * width.
 *
 *       currentWater = height * width;
 *
 * 4. FIND MAXIMUM WATER:
 *    - Compare currentWater with maxWater.
 *    - If currentWater is greater, update maxWater.
 *    - Continue checking all possible pairs.
 *
 *       maxWater = Math.max(maxWater, currentWater);
 *
 * 5. WHY DO WE TAKE MINIMUM HEIGHT?
 *    - Water can only reach the height of the shorter line.
 *    - Even if one line is very tall, water will overflow
 *      from the shorter line.
 *
 * 6. EXAMPLE:
 *
 *    height = [1, 8, 6, 2, 5, 4, 8, 3, 7]
 *
 *    Suppose we select:
 *       i = 1, j = 8
 *
 *       First line height  = 8
 *       Second line height = 7
 *
 *       height = min(8, 7) = 7
 *       width  = 8 - 1 = 7
 *
 *       water = 7 * 7 = 49
 *
 *    - After checking all possible pairs,
 *      maximum water = 49.
 *
 * 7. TIME AND SPACE COMPLEXITY:
 *
 *    - Time Complexity: O(N^2)
 *      Because we use nested loops to check every pair.
 *
 *    - Space Complexity: O(1)
 *      Because we use only a few extra variables.
 *
 * 8. FINAL GOAL:
 *    - Check all possible pairs of lines.
 *    - Calculate the water for each pair.
 *    - Return the maximum water found.
 */

/**
 * CONTAINER WITH MOST WATER - 2 POINTER APPROACH
 *
 * 1. APPROACH:
 *    - Instead of checking every possible pair using nested loops,
 *      we use two pointers to reduce time complexity.
 *
 *    - Initialize two pointers:
 *        lp = 0                 // Left pointer
 *        rp = height.size() - 1 // Right pointer
 *
 *    - Both pointers start at opposite ends of the ArrayList.
 *
 * 2. CALCULATE WATER:
 *    - Run a while loop until lp < rp.
 *    - Calculate the height of the container using the smaller line.
 *
 *        ht = Math.min(height.get(lp), height.get(rp));
 *
 *    - Calculate the width between the two lines.
 *
 *        width = rp - lp;
 *
 *    - Calculate the current water capacity.
 *
 *        currentWater = ht * width;
 *
 * 3. UPDATE MAXIMUM WATER:
 *    - Compare currentWater with maxWater.
 *    - Store the greater value in maxWater.
 *
 *        maxWater = Math.max(maxWater, currentWater);
 *
 * 4. MOVE THE POINTERS:
 *
 *    - If left height is smaller than or equal to right height:
 *
 *        lp++;
 *
 *      Move the left pointer one step forward.
 *
 *    - Otherwise:
 *
 *        rp--;
 *
 *      Move the right pointer one step backward.
 *
 * 5. WHY DO WE MOVE THE SMALLER HEIGHT POINTER?
 *    - Water capacity depends on the smaller of the two heights.
 *    - If we move the taller height pointer, the width decreases
 *      but the smaller height remains the limiting height
 *      or becomes even smaller.
 *    - So, moving the taller pointer cannot give us a larger area.
 *
 *    - By moving the smaller height pointer, we get a chance
 *      to find a taller line and increase the water capacity.
 *
 * 6. LOOP CONDITION:
 *
 *        while (lp < rp)
 *
 *    - Continue calculating water while both pointers
 *      have not crossed each other.
 *    - Stop when lp == rp because we need two different lines.
 *
 * 7. FINAL RESULT:
 *    - After checking the possible containers using two pointers,
 *      return maxWater.
 *
 * 8. TIME AND SPACE COMPLEXITY:
 *
 *    - Time Complexity: O(N)
 *      Because both pointers move towards each other.
 *      Each pointer moves at most N times.
 *
 *    - Space Complexity: O(1)
 *      Because we use only a few extra variables.
 *
 * 9. IMPORTANT:
 *    - Brute Force: Checks every possible pair. O(N^2)
 *    - Two Pointer: Efficiently finds maximum water. O(N)
 *
 *    TWO POINTER = START FROM BOTH ENDS + MOVE SMALLER HEIGHT
 */

public class ContainerWater {
    // brute force approach -> O(n^2)
    //creating a pair function
    // public static int storeWater(ArrayList<Integer> height){
    //     int maxWater = 0;
    //     for(int i=0;i<height.size();i++){
    //         for(int j=i+1;j<height.size();j++){

    //             int ht = Math.min(height.get(i), height.get(j));
    //             int width = j-i;
    //             int currWater = ht * width;

    //             maxWater = Math.max(maxWater, currWater);
    //         }

    //     }
    //     return maxWater;
    // }

    // optimize approach -> 2 pointer 
    //TC- O(n)
    public static int storeWater(ArrayList<Integer> height){
        int maxWater = 0;
        int lp = 0;
        int rp= height.size()-1;
        while(lp<rp){
            //calculate water
            int ht = Math.min(height.get(lp), height.get(rp));
            int width = rp-lp;
            int currWater = ht * width;
            maxWater = Math.max(maxWater, currWater);

            // update pointers
            if(height.get(lp)<height.get(rp)){
                lp++;
            }else{
                rp--;
            }
        }
        return maxWater;
    }

    public static void main(String[] args) {
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);

        System.out.println("maxWater stored:"+storeWater(height));
    }
    
}
