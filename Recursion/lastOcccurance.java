package Recursion;

public class lastOcccurance {
    public static int lastOccurance(int arr[],int key,int i){
        // base case
        if(i == arr.length){
            return -1;
        }
        //call
        int isFound = lastOccurance(arr, key, i+1);

        // work
        if(isFound == -1 && arr[i] == key){
            return i;
        }

        return isFound;
    }
    public static void main(String[] args) {
        int arr[] = {1,8,3,4,6,5,7,5,9};
        int key = 5;
        System.out.print(lastOccurance(arr, key, 0));

    }
}
