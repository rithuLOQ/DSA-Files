package Leetcode;
//https://leetcode.com/problems/check-divisibility-by-digit-sum-and-product/submissions/2116397540/?envType=daily-question&envId=2026-08-22
public class checkingDivisibility {
    public static boolean checkDivisibility(int n) {
        int original = n;
        int sum = 0;
        int product = 1;
        while (n > 0){
            int temp = n%10;
            sum += temp;
            product *= temp;
            n /= 10;
        }
        return (original % (sum+product))==0;
    }

    public static void main(String[] args) {
        System.out.println(checkDivisibility(99));
    }
}
