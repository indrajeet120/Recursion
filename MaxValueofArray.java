package Recursion;

public class MaxValueofArray {
    static int maxvalue(int arr[] , int idx){
        if(idx == arr.length-1){
            return arr[idx];
        }
         int smallans =maxvalue(arr, idx+1);

        return Math.max(smallans, arr[idx]);
    }
    public static void main(String[] args) {
        int arr[] = {5,6,7,8,9,17,23,3,0};
        System.out.println(maxvalue(arr, 0));
    }
    
}
