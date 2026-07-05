package Leetcode;

public class anagram {
    public static boolean isAnagram(String s, String t) {
        //right code for wrong question
        if (s.length()==0){
            return false;
        }
        if (s.startsWith(t)){
            return true;
        }
        return isAnagram(s.substring(1),t);
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("anagram","nagaram"));
    }
}
