package Recursion;
//Q- given an array , print its all value recursivally.

public class ArrayRecursion {
    static void ArrRecursion(int arr[], int idx){
        // base case
        int n = arr.length;
        if(idx==n){
            return ;
        }
        //self work
        System.out.println(arr[idx]);

        //recursive work
        ArrRecursion(arr, idx+1);
    }
        public static void main(String[] args) {
            int arr[] = {5,4,2,3};
            ArrRecursion(arr, 0);
        }    
}
