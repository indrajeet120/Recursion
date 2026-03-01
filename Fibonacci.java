package Recursion;

public class Fibonacci {  //tc- O(n)
    //recursion function to calculate n fibonacci number
    static int fib(int n){
        //base case
        if(n==0||n==1){
            return n;
        }
        
      //subproblem - recursive work

        int prev = fib(n-1);

        int prevprev = fib(n-2);

        //self work
        return prev + prevprev;
    }
    public static void main(String[] args) {
        // for(int i = 0; i<=15;i++){    //print all term
        //     System.out.println(fib(i));
        // }
        System.out.println(fib(0)); //print the nth term 
    }
}
