package Recursion;
//Q- find the target in a arr-----
// public class SearchArray {
//     static boolean Search(int arr[], int n, int target,int idx){
//           if(idx == n) return false;

import java.util.ArrayList;

//           if(arr[idx] == target) return true;

//           return Search(arr, n, target, idx+1);
//     }      
//     public static void main(String[] args) {
//         int arr[] = {4,12,54,14,3,8,6,1};
//         int target = 70;
//         if(Search(arr,arr.length,target,0)){
//             System.out.println("yes");
//         }else{
//             System.out.println("no");
//         }
//     }
// }



//Q - find the idx if target exist----

// public class SearchArray {
//     static int findIdx(int arr[], int target, int idx, int n){
//         if(idx>=n) return -1;

//         if(arr[idx] == target) return idx;
        
//         return findIdx(arr, target, idx+1, n);

//     }

//     public static void main(String[] args) {
//         int arr[] = {1,2,3,5,4};
//         int target = 4;
//         int n= arr.length;
//         System.out.println(findIdx(arr, target, 0, n));
//     }
// }



//Q- FIND ALL IDX OF THE TARGET---

// public class SearchArray {
//     static void findIdx(int arr[], int n , int traget, int idx){
//         //base case
//         if(idx>= n){
//             return;
//         }
//         //self work
//         if(arr[idx] == traget){
//             System.out.println(idx);
//         }

//         findIdx(arr, n, traget, idx+1);
//     }

//     public static void main(String[] args) {
//         int arr[] = {1,2,3,2,2,4,5};
//         int target = 2;
//         int n = arr.length;
//         findIdx(arr, n, target, 0);
//     }
// }



//Q - using arraylist----
public class SearchArray {

    static ArrayList<Integer> AllIdx(int arr[] , int n, int target, int idx){
      ArrayList<Integer> ans = new ArrayList<>();
        //base case
        if(idx>=n){
            return ans; // empty arraylist

        }

        //self work
        if(arr[idx] == target){
            ans.add(idx);
        }

        ArrayList<Integer> smallans = AllIdx(arr, n, target, idx+1);

        ans.addAll(smallans);

        return ans;
    }

    public static void main(String[] args) {
        int arr[] = {1,2,4,4,5,4};
        int traget = 4;
        int n = arr.length;
        ArrayList<Integer> ans = AllIdx(arr,n,traget,0);
        for(Integer i: ans){
            System.out.println(i);
        }
    }
}