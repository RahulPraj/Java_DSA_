package Recursion;
// check if the array is sorted or not
//time complexity -> O(N)
// space complexity -> O(n)


public class ArraySorted {

    public static boolean isSorted(int arr[],int i){
        // base case
        if(i == arr.length-1){
            return true;
        }
        // kam
        if(arr[i] > arr[i+1]){
            return false;
        }

        // call
        return isSorted(arr, i+1);
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6};
        System.out.println(isSorted(arr, 0));

    }
}
