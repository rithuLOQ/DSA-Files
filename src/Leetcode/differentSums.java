package Leetcode;

public class differentSums {
    //https://leetcode.com/problems/divisible-and-non-divisible-sums-difference/submissions/2014611752/
    public static int differenceOfSums(int n, int m) {
        int num1=0;
        int num2=0;
        for (int i = 1; i <= n ; i++) {
            if (i%m==0){
                num2+=i;
            }
            else {
                num1+=i;
            }
        }
        return num1-num2;
    }

    public static void main(String[] args) {
        System.out.println(differenceOfSums(5,6));
    }
}
