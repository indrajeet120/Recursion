package Recursion;

import java.util.Scanner;
//Q=> remove all occurrence of 'a' in a
public class RemoveOccurrences {
    static String remove(String s, int idx){
        if(idx == s.length()) return " ";
        String smallans = remove(s, idx+1);

        char currchar = s.charAt(idx);
        if(currchar != 'a'){
            return currchar+smallans;
        }else{
            return smallans;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(remove(s,0));
    }
}
