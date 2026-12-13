package Leetcode;
//https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/description/
public class firstOccurance {
    public int strStr(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        for (int i = 0; i <= n-m; i++) {
            boolean matching=true;
            for (int j = i; j < i+m; j++) {
                if (text.charAt(j) != pattern.charAt(j-i)){
                    matching=false;
                    break;
                }
            }
            if (matching){
                return i;
            }
        }
        return -1;
    }
}
