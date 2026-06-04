package Leetcode;

public class perfectNumber {
    public static boolean checkPerfectNumber(int num) {
        int save=num;
        int n=0;
        for (int i=1;i<=num/2;i++){
            if (num%i==0){
                n+=num%i;
                n+=i;
            }
        }
        if (n==num){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(checkPerfectNumber(28));
    }
}
