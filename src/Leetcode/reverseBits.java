package Leetcode;
//https://leetcode.com/problems/reverse-bits/
public class reverseBits {
    public static int reverseBits(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            // 1. Shift result left to make room for the new bit
            result <<= 1;
            // 2. Take the last bit of n and add it to result
            result |= (n & 1);
            // 3. Shift n right to bring the next bit to the last position
            n >>= 1;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(reverseBits( 2147483644));
    }
}
