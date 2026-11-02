package Recursion;
//find the first accurance of an element from an array
// TC -> O(n);
//SC -> O(n)

public class FirstOccarance {
    public static int firstOccurance(int arr[],int key, int i){

        // base case
        if(i == arr.length){
            return -1;
        }

        //kam
        if(arr[i] == key){
            return i;
        }

        //call
        return firstOccurance(arr, key, i+1);

    }
    public static void main(String[] args) {
        int arr[] = {1,8,3,4,6,5,7,5,9};
        int key = 5;
        System.out.print(firstOccurance(arr, key, 0));
    }
}
