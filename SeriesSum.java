package Recursion;

import java.util.Scanner;

// public class SeriesSum {
//     static int seriesSum1(int n){
//         if(n==0){
//             return 0;
//         }
//         return seriesSum1(n-1) +n;

//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         System.out.println(seriesSum1(n));
//     }
// }





//SUM OF DIGIT WITH ALTERNATIVE SING-----------
public class SeriesSum {  // if n=5, 1-2+3-4+5= 3

    static int SeriesSum(int n){
        if(n==0) return 0;
        if(n%2==0){
            //even
            return SeriesSum(n-1)-n;

        }else{
            //odd
            return SeriesSum(n-1)+n;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(SeriesSum(n));
    }
}