package Leetcode;

public class missingBinaryNum {
    public static void main(String[] args) {
        int a=1;
        for (int i = 0; i < 10; i++) {
            String a1=Integer.toBinaryString(a);
            System.out.println(a1);
            a=a+1;
        }
    }
}
