package Leetcode.examDays;

public class anagram {
    public static String isAnagram(String s, String t) {
        String reversed = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            reversed += s.charAt(i);
        }
        return reversed;
    }

    public static void main(String[] args) {
        String x=isAnagram("anagram","nagaram");
        System.out.println(x);
    }
}
