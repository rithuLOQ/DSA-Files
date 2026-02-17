package Leetcode;

import java.math.BigInteger;
//https://leetcode.com/problems/add-binary/?envType=daily-question&envId=2026-02-15
public class binaryAddition {
    public static String addBinary(String a, String b) {
        BigInteger a1=new BigInteger(a,2);
        BigInteger b1=new BigInteger(b,2);
        BigInteger sum=a1.add(b1);
        return sum.toString(2);
    }
    public static String addBinaryLogic(String a, String b) {

        StringBuilder res = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        while(i >= 0 || j >= 0 || carry == 1) {

            int sum = carry;

            if(i >= 0) sum += a.charAt(i--) - '0';
            if(j >= 0) sum += b.charAt(j--) - '0';

            res.append(sum % 2);
            carry = sum / 2;
        }

        return res.reverse().toString();
    }
    public static void main(String[] args) {
        System.out.println(addBinary("10100000100100110110010000010101111011011001101110111111111101000000101111001110001111100001101","110101001011101110001111100110001010100001101011101010000011011011001011101111001100000011011110011"));
    }
}
