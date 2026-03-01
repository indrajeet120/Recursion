package Recursion;

import java.util.Scanner;

//long division methods--------
// public class GCDofTwoNum {
//     static int gcd(int x, int y){
//         while (x%y != 0) {
//             int rem = x%y;
//             x= y;
//             y = rem;
            
//         }
//         return y;

//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int x = sc.nextInt();
//         int y = sc.nextInt();
//         System.out.println("GCD of "+x +" "+ "and"+" " + y +"=:" +gcd(24, 15));
//     }
    
// }



//method 2 -  Euclids algo-
public class GCDofTwoNum {

    static int gcd(int x, int y){
        if(y==0) return x;
        return gcd(y, x%y);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int  x = sc.nextInt();
        int y = sc.nextInt();
        System.out.println(gcd(x,y));
    
    }
}
