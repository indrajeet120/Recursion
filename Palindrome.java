package Recursion;

import java.util.Scanner;

// public class Palindrome {
//     static String   revers(String s, int idx){

//     if(idx == s.length()) return "";
//      String smallans = revers(s, idx+1);

//      return smallans+s.charAt(idx);
    
        
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String s =  sc.nextLine();

//         String rev = revers(s, 0);

//         if(rev.equals(s)){
//             System.out.printf("%s is Palindrome",s);
//         }else{
//             System.out.printf("%s is not palindrome",s);
//         }

//     }
    
// }




//ANOTHER METHODS----
public class Palindrome {

    static boolean isPalindrome(String s, int l, int r){
        if(l>=r) return true;
        return (s.charAt(l) == s.charAt(r) && isPalindrome(s, l+1,r-1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(isPalindrome(s, 0, s.length()-1));
    }
}