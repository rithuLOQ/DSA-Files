package Leetcode;
//https://leetcode.com/problems/smallest-divisible-digit-product-i/submissions/2096980771/?envType=daily-question&envId=2026-08-06
public class smallestGreaterNumberDivisible {
    public static int smallestNumber(int n, int t) {
        while (!verify(n , t)){
            n++;
        }
        return n;
    }
    private static boolean verify(int i, int t){
       int num = 1;
       while (i > 0){
           num = num * (i % 10);
           i/=10;
       }
       return num % t == 0;
    }

    public static void main(String[] args) {
        System.out.println(smallestNumber(15 , 3));
    }
}
