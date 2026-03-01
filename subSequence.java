package Recursion;

import java.util.ArrayList;

// public class subSequence {
//     static ArrayList<String> getSSQ(String s){
//         ArrayList<String> ans = new ArrayList<>();

//         if(s.length()==0){
//             ans.add(" ");
//             return ans;
//         }

//         char curr = s.charAt(0);
//         ArrayList<String> smallans = getSSQ(s.substring(1 ));

//         for(String ss: smallans){
//             ans.add(ss);
//             ans.add(curr+ss);

//         }
//         return ans;
//     }

//     public static void main(String[] args) {
//         ArrayList<String> ans = getSSQ("abc");
//         for(String ss: ans){
//             System.out.println(ss);
//         }
//     }
// }



//Q=> GIVE A STRING , WRITE A METHOD TO PRINT ALL ITS SUBSEQUENCE----
public class subSequence {

    static void printsqq(String s,String currans){
        if(s.length() == 0){
            System.out.println(currans);
            return;
        }

        char curr = s.charAt(0);
        String remString = s.substring(1);
        printsqq(remString, currans+curr);
        printsqq(remString, currans);
    }

    public static void main(String[] args) {
        printsqq("abc", " ");
    }
}