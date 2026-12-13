package Leetcode;

import java.util.ArrayList;

public class reverseingVowels {
    public static String reverseVowels(String s) {
        if (s==null){
            return s;
        }
        char[] word = s.toCharArray();
        ArrayList<Integer> list=new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i)=='i' || s.charAt(i)=='o' || s.charAt(i)=='u' || s.charAt(i)=='A' || s.charAt(i)=='E' || s.charAt(i)=='I' || s.charAt(i)=='O' || s.charAt(i)=='U'){
                list.add(i);
            }
        }
        int start=0;
        int end=list.size()-1;
        while (start<end){
            char temp = word[list.get(start)];
            word[list.get(start)] = word[list.get(end)];
            word[list.get(end)] = temp;
            start++;
            end--;
        }
        return new String(word);
    }

    public static String reverseVowels2(String s){
        char[] word = s.toCharArray();
        String vowel="aeiouAEIOU";
        int start = 0;
        int end = word.length-1;
        while (start < end){
            while (vowel.indexOf(word[start])==-1 && start < end){
                start++;
            }
            while (vowel.indexOf(word[end])==-1 && start < end){
                end--;
            }

            char temp = word[start];
            word[start] = word[end];
            word[end] = temp;
            start++;
            end--;
        }

        return new String(word);
    }

    public static void main(String[] args) {
        System.out.println(reverseVowels2("IceCreAm"));
    }
}
