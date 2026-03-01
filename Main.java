package Recursion;
// Q- WRITE A PROGRAM TO PRINT ALL NATURAL NUMBERS FROM n TO 1 USING RECURSION----------------

import java.util.Scanner;

public class Main {
   static void printDecreasing(int n){
    //base case 
    if(n==1){
        System.out.print(1);
        return;
    }
    
    //self work
    System.out.print(n +" ");
    //recursion work
    printDecreasing(n-1);
   }
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    printDecreasing(n);
   }
    
    
}




