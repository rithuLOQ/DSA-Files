package Leetcode;
//https://leetcode.com/problems/reverse-integer/submissions/1930378326/
public class revNumber {
    public static int reverse(int x) {
        long rev=0;
        while (x!=0){
            rev=(rev*10)+(x%10);
            x/=10;
        }
        if (rev > Integer.MAX_VALUE || rev < Integer.MIN_VALUE) {
            return 0; // Or throw an exception, depending on requirements
        }
        return (int) rev;
    }

    public static void main(String[] args) {
        System.out.println(reverse(1534236469));
    }
}
