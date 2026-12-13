package Leetcode;
//https://leetcode.com/problems/count-good-numbers/
public class goodNumber {
    static long MOD = 1000000007L;
    public static long countGoodNumbers(long n) {
        long evenCount = (n + 1) / 2;
        long oddCount = n / 2;
        long eValue = power(5, evenCount);
        long oValue = power(4, oddCount);
        return (int) ((eValue * oValue) % MOD);
    }

    private static long power(long base, long exp) {
        long result = 1;
        while (exp > 0){
            if (exp % 2 == 1){
                result = (result * base) % MOD;
            }
            base = (base * base) % MOD;
            exp = exp / 2;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(countGoodNumbers(50));
    }
}
