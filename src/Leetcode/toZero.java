package Leetcode;
//https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/
public class toZero {
    public static int numberOfSteps(int num) {
        int c=0;
        return helper(num,c);
    }
    private static int helper(int n,int c){
        if (n==0){
            return c;
        }
        if (n%2!=0){
            return helper(n-1,c+1);
        }
        return helper(n/2,c+1);
    }


    public static void main(String[] args) {
        System.out.println(numberOfSteps(123));
    }
}
