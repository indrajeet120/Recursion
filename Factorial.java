package Recursion;

public class Factorial {
    static int factorial(int n){
        //base case
        if(n==0) return 1;
        //smaller problem- recursive work
        int smallAns = factorial(n-1);
        //big problem - self work
        return n*smallAns;
    }
    public static void main(String[] args) {
        System.out.println(factorial(5));
    }
}
