package Leetcode;

import java.util.Arrays;

public class LongCommonPrefix {
    public static String longestCommonPrefix(String[] str) {
//        int n=str[0].length();
//        String n1=str[0];
//        for (String lenght:str)
//        {
//            if (lenght.length()<n){
//                n=lenght.length();
//                n1=lenght;
//            }
//        }
//        for (String)
        return "";
    }
    public static void main(String[] args) {
        String[] str={"flower","flow","flight"};
//        String ans=longestCommonPrefix(str);
//        System.out.println(ans);
        int n=str[0].length();
        String n1=str[0];
        for (String lenght:str)
        {
            if (lenght.length()<n){
                n=lenght.length();
                n1=lenght;
            }
        }
        System.out.println(n);
        System.out.println(n1);
    }
}
