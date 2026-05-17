package Leetcode;
//https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/submissions/1938858975/
public class subProductSum {
    public static int subtractProductAndSum(int n) {
        int sum=0;
        int product=1;
        while (n>0){
            sum+=n%10;
            product*=n%10;
            n/=10;
        }
        return product-sum;
    }

    public static void main(String[] args) {
        int n=10234;
        System.out.println(subtractProductAndSum(4421));
    }
}
