package Leetcode;

public class StringScore {
    public static int scoreOfString(String s) {
        int n=0;
        for (int i = 0; i < s.length()-1; i++) {
            n+=Math.abs((int)s.charAt(i)-(int)s.charAt(i+1));
        }
        return n;
    }

    public static void main(String[] args) {
        System.out.println(scoreOfString("zaz"));
    }
}
