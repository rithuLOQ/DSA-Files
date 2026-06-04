package Leetcode;

public class addingString {
    public String addStrings(String num1, String num2) {
        long a=Long.parseLong(num1);
        long b=Long.parseLong(num2);
        long c=a+b;
        return String.valueOf(c);
    }
}
