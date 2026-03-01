package Recursion;

public class SumOfArray {
    static int som(int arr[], int idx){
        if(idx== arr.length-1){
            return arr[idx];
        }
        int smallans = som(arr, idx+1);

        return smallans+arr[idx];
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6};
        System.out.println(som(arr,0));
    }
    
}
