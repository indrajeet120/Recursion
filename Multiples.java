package Recursion;

import java.util.Scanner;

public class Multiples {
    static void print_Multiples(int n, int k){
        //base case
        if(k==0){
           // System.out.println(n);
            return;
        }
        //recursion work
        print_Multiples(n, k-1); //5,,10,15
        //self work
        System.out.println(n*k); 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        print_Multiples(n, k);
        
    }
}
