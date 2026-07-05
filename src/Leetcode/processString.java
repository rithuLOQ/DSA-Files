package Leetcode;
//https://leetcode.com/problems/process-string-with-special-operations-i/description/?envType=daily-question&envId=2026-06-16
public class processString {
    public static String processStr(String s) {
        String finalStr="";
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i)>='a' && s.charAt(i)<='z'){
                finalStr+=s.charAt(i);
            }
            if (s.charAt(i) == '#') {
                String duplicate=finalStr;
                finalStr+=duplicate;
            }
            if (s.charAt(i)=='%'){
                finalStr = new StringBuilder(finalStr).reverse().toString();
            }
            if (s.charAt(i)=='*'){
                if (finalStr.length()>0){
                    finalStr = finalStr.substring(0, finalStr.length() - 1);
                }
            }
        }
        return finalStr;
    }
    public static char processStr(String s, long k) {
        String finalStr="";
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i)>='a' && s.charAt(i)<='z'){
                finalStr+=s.charAt(i);
            }
            if (s.charAt(i) == '#') {
                String duplicate=finalStr;
                finalStr+=duplicate;
            }
            if (s.charAt(i)=='%'){
                finalStr = new StringBuilder(finalStr).reverse().toString();
            }
            if (s.charAt(i)=='*'){
                if (finalStr.length()>0){
                    finalStr = finalStr.substring(0, finalStr.length() - 1);
                }
            }
        }
        if (finalStr.length()>k){
            return finalStr.charAt((int)k);
        }
        return '.';
    }
    public static void main(String[] args) {
        System.out.println(processStr("z*#"));
    }
}
