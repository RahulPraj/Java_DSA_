// Divide and conquer means break big problems in small parts and solve them 
// and then make a one solution at the end
/**
 * MERGE SORT (Divide and Conquer Algorithm)
 *
 * 1. What is Merge Sort?
 *    - Merge Sort is a sorting algorithm based on Divide and Conquer.
 *    - Isme hum array ko chhote parts mein divide karte hain,
 *      unhe sort karte hain aur phir merge karke sorted array banate hain.
 *
 * 2. Merge Sort works in 3 steps:
 *    - Divide
 *    - Sort
 *    - Merge
 *
 * 3. DIVIDE:
 *    - Sabse pehle array ka middle index find karte hain.
 *
 *    Formula:
 *    mid = si + (ei - si) / 2;
 *
 *    - si  = Starting index
 *    - ei  = Ending index
 *    - mid = Middle index
 *
 *    - Array ko two halves mein divide karte hain:
 *      Left Part  = si to mid
 *      Right Part = mid + 1 to ei
 *
 *    - Ye process recursively repeat hota hai jab tak
 *      har part mein sirf ek element na bach jaaye.
 *
 * 4. BASE CASE:
 *    - Jab si >= ei ho jaaye, recursion stop kar dete hain.
 *    - Iska matlab hai ki array mein ek hi element ya koi
 *      element nahi bacha.
 *    - Single element already sorted hota hai.
 *
 *    if (si >= ei) {
 *        return;
 *    }
 *
 * 5. RECURSIVE CALL:
 *    - mergeSort(arr, si, mid) calls mergeSort for the left half.
 *    - mergeSort(arr, mid + 1, ei) calls mergeSort for the right half.
 *    - Dono halves independently sort ho jaate hain.
 *
 * 6. MERGE:
 *    - Jab left aur right dono parts sorted ho jaate hain,
 *      tab hum unhe merge karke ek sorted part banate hain.
 *
 *    - Ek temporary array (temp[]) create karte hain.
 *    - Do pointers use karte hain:
 *        i = Left part ka starting index
 *        j = Right part ka starting index
 *
 *    - Dono parts ke current elements compare karte hain.
 *    - Jo element chhota hota hai, use temp array mein add karte hain.
 *    - Jis part se element liya hai, uska pointer aage move karte hain.
 *    - Ye process tab tak chalta hai jab tak kisi ek part ke
 *      saare elements traverse nahi ho jaate.
 *
 * 7. REMAINING ELEMENTS:
 *    - Agar left part mein elements bach jaate hain, toh unhe
 *      temp array mein copy kar dete hain.
 *    - Agar right part mein elements bach jaate hain, toh unhe
 *      bhi temp array mein copy kar dete hain.
 *
 * 8. COPY BACK:
 *    - Finally, temp array ke saare sorted elements ko original
 *      array mein wapas copy kar dete hain.
 *
 * 9. Repeat this process until the entire array is sorted.
 *
 * EXAMPLE:
 *
 *    Original Array:
 *    [6, 3, 9, 5, 2, 8]
 *
 *    DIVIDE:
 *    [6, 3, 9]        [5, 2, 8]
 *
 *    Divide again:
 *    [6, 3] [9]       [5, 2] [8]
 *
 *    Single elements:
 *    [6] [3] [9]      [5] [2] [8]
 *
 *    MERGE:
 *    [3, 6] [9]       [2, 5] [8]
 *
 *    Merge again:
 *    [3, 6, 9]        [2, 5, 8]
 *
 *    FINAL MERGE:
 *    [2, 3, 5, 6, 8, 9]
 *
 * 10. TIME COMPLEXITY:
 *     - Best Case    : O(n log n)
 *     - Average Case : O(n log n)
 *     - Worst Case   : O(n log n)
 *
 * 11. SPACE COMPLEXITY:
 *     - O(n) auxiliary space for the temporary array.
 *     - Recursive call stack uses O(log n) space.
 *
 * IMPORTANT:
 *     - Divide = Break array into smaller parts.
 *     - Recursion = Sort both parts independently.
 *     - Merge = Combine sorted parts into one sorted array.
 */

public class MergeSort {

    // print sorted array
    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    // function for MergeSort array recursive 
    public static void mergeSort(int arr[],int si,int ei){

        //base case
        if(si >= ei){
            return;
        }

        //1.kaam
        //middle
        int mid = si + (ei-si)/2;
        //left mergesort
        mergeSort(arr, si, mid);
        // right mergesort
        mergeSort(arr, mid+1, ei);

        //merge all the sorted array
        merge(arr, si, mid, ei);
    }

    //merge the small small mergesort in single solution
    public static void merge(int arr[],int si,int mid,int ei){
        int temp[] = new int[ei-si+1];
        int i = si; //iterator for left part
        int j = mid+1; //iterator for right part
        int k = 0; //iterator for temp arr

        // condition
        // first part of array
        while (i <= mid && j <= ei) {
            if(arr[i] < arr[j]){
                temp[k] = arr[i];
                i++;
            }else{
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        // second part of array left part elements
        while(i<=mid){
            temp[k]=arr[i];
            i++;
            k++;
        }
        // right part
        while(j <= ei){
            temp[k] = arr[j];
            j++;
            k++;
        }

        // copy temp to original arr
        for (k = 0, i = si; k < temp.length; i++, k++) {
            arr[i] = temp[k];
        }

    }
    
    public static void main(String[] args) {
        int arr[] = {6,3,9,5,2,8}; 
        mergeSort(arr, 0, arr.length-1);
        printArr(arr);
    }
}
