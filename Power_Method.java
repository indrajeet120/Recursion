 package Recursion;

//  public class Power_Method {

//     static int pow(int p , int q){
//         //base case
//         if(q==0) return 1;
//         //reursion work
//         int smallAns = pow(p, q-1);

//         return smallAns*p;
//     }
//     public static void main(String[] args) {
//         System.out.println(pow(5, 4));
//     }
// }




//ANOTHER METHODS------------------

public class Power_Method {

    static int pow(int p, int q){
        if(q==0) return 1;
        int smallAns = pow(p, q/2);

        if(q%2==0){ //even
            return smallAns*smallAns;

        }return p* smallAns * smallAns;
    }
    public static void main(String[] args) {
        System.out.println(pow(5, 4));
    }
}