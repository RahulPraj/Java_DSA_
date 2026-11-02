/**
 * Search in Rotated Sorted Array
 *
 * 1. We are given a sorted array with distinct elements, but the
 *    array may be rotated at an unknown pivot index.
 *
 *    Example:
 *    Original: [0, 1, 2, 4, 5, 6, 7]
 *    Rotated:  [4, 5, 6, 7, 0, 1, 2]
 *
 * 2. Our goal is to find the index of the given target.
 *    If the target is not present, return -1.
 *
 * 3. We use Modified Binary Search to solve this problem
 *    in O(log n) time.
 *
 * 4. Find the middle index:
 *
 *    mid = si + (ei - si) / 2;
 *
 * 5. First check whether arr[mid] == target.
 *    If yes, return mid because the target is found.
 *
 * 6. Now check which half of the array is sorted.
 *
 *    CASE 1: LEFT HALF IS SORTED
 *
 *    Condition:
 *    arr[si] <= arr[mid]
 *
 *    - If target lies between arr[si] and arr[mid],
 *      search in the left half.
 *
 *      si <= target <= mid
 *      ei = mid - 1;
 *
 *    - Otherwise, search in the right half.
 *      si = mid + 1;
 *
 *    CASE 2: RIGHT HALF IS SORTED
 *
 *    Condition:
 *    arr[si] > arr[mid]
 *
 *    - If target lies between arr[mid] and arr[ei],
 *      search in the right half.
 *
 *      mid < target <= ei
 *      si = mid + 1;
 *
 *    - Otherwise, search in the left half.
 *      ei = mid - 1;
 *
 * 7. Repeat the process until the target is found or
 *    the search range becomes empty (si > ei).
 *
 * 8. If the target is not found, return -1.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

public class Search {
    public static int searchSortedArr(int arr[],int tar, int si, int ei){
        //base case
        if(si > ei){
            return -1;
        }

        //kaam
        //find mid
        int mid = si + (ei-si)/2;

        // if we got the index
        if(arr[mid]==tar){
            return mid;
        }

        //sorting in L1
        //LEFT PART
        if(arr[si] <= arr[mid] ){
            //case:1
            //left
            if(arr[si]<=tar && tar <= arr[mid]){
               return  searchSortedArr(arr, tar, si, mid-1);
            }else{
                return  searchSortedArr(arr, tar, mid+1, ei);
            } 
        }else{
            //L2
            //right part
            if(arr[mid] <= tar && tar <= arr[ei]){
               return searchSortedArr(arr, tar, mid+1, ei);
            }else{
               return  searchSortedArr(arr, tar, si, mid-1);
            }
        }
        
    }
    public static void main(String[] args) {
        int arr[] = {4, 5, 6, 7, 0, 1, 2};
        int tar = 0;
        int Indx = searchSortedArr(arr, tar, 0, arr.length-1);
        System.out.print(Indx);

    }
}
