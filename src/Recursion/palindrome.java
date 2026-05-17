package Recursion;

public class palindrome {
    public static boolean isPalindrome(int n){
        return n==reverseNum3(n);
    }
    static int reverseNum3(int n){
        //as we know that this gives the number of digits
        int digits=(int) Math.log10(n)+1;
        return helper(n,digits);
    }
    private static int helper(int n, int arg){
        if (n<=0){
            return 0;
        }
        return  (int) ((n%10)*Math.pow(10,arg-1)+ helper(n/10,arg-1));
    }

    public static void main(String[] args) {
        System.out.println(reverseNum3(-121));
    }
}
