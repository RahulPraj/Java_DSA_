/**
 * QUICK SORT (Divide and Conquer Algorithm)
 *
 * 1. Quick Sort is a sorting algorithm based on Divide and Conquer.
 *
 * 2. It works in three main steps:
 *    - Pivot: Select an element as a pivot.
 *    - Partition: Arrange smaller and greater elements around the pivot.
 *    - Recursion: Apply Quick Sort on left and right parts.
 *
 * 3. PIVOT:
 *    - We select the last element of the array as the pivot.
 *    - Example: [6, 3, 9, 8, 2, 5]
 *    - Pivot = 5
 *
 * 4. PARTITION:
 *    - Our goal is to place the pivot at its correct sorted position.
 *    - All elements smaller than or equal to the pivot go to its left.
 *    - All elements greater than the pivot go to its right.
 *
 * 5. Understand i and j:
 *    - i = si - 1: It represents the boundary of smaller elements.
 *    - j = si: It is used to traverse the array and check each element.
 *
 *    - Initially, i = -1 (when si = 0).
 *    - Whenever arr[j] <= pivot:
 *        1. Increment i by 1.
 *        2. Swap arr[i] and arr[j].
 *    - This creates and maintains space for smaller elements on the left.
 *
 * 6. FINAL PIVOT SWAP:
 *    - After checking all elements, increment i by 1.
 *    - Swap the pivot with arr[i].
 *    - Now the pivot reaches its correct sorted position.
 *
 * 7. RECURSION:
 *    - Apply Quick Sort on the left part of the pivot.
 *    - Apply Quick Sort on the right part of the pivot.
 *    - The pivot itself does not need to be sorted again.
 *
 * 8. BASE CASE:
 *    - If si >= ei, stop recursion.
 *    - A single element is already sorted.
 *
 * EXAMPLE:
 *
 *    Original Array:
 *    [6, 3, 9, 8, 2, 5]
 *
 *    Pivot = 5
 *
 *    After Partition:
 *    [3, 2, 5, 8, 6, 9]
 *
 *    Left Part  = [3, 2]
 *    Pivot      = 5
 *    Right Part = [8, 6, 9]
 *
 *    Apply Quick Sort recursively on both parts.
 *
 *    Final Sorted Array:
 *    [2, 3, 5, 6, 8, 9]
 *
 * TIME COMPLEXITY:
 *    Best Case    : O(n log n)
 *    Average Case : O(n log n)
 *    Worst Case   : O(n^2)
 *
 * SPACE COMPLEXITY:
 *    Average Case : O(log n) recursion stack.
 *    Worst Case   : O(n) recursion stack.
 */

// worst case time complexity ->O(n^2) only occurse when your pivot element is always the smallest or largest element in array (case of ascending or decending)
public class QuickSort {

    public static void sorting(int arr[],int si, int ei){

        // base case
        if(si >= ei){
            return;
        }
        //kaam
        int Indx = partition(arr,si,ei);

        //call
        sorting(arr, si, Indx-1);
        sorting(arr, Indx+1, ei);

    }

    public static int partition(int arr[],int si,int ei){
        int pivot = arr[ei];
        int i = si-1;
        for(int j = si; j<ei;j++){

            if(arr[j]<pivot){
                i++;
                //swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i]=temp;

            }
        }
        //seting pivot
        i++;
        int temp = pivot;
        arr[ei]= arr[i];
        arr[i] = temp;

        return i;
    }
    // print sorted array
    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
   public static void main(String[] args) {
    int arr[] = {6,3,9,8,2,5};
    sorting(arr, 0, arr.length-1);
    printArr(arr);

   } 
}
