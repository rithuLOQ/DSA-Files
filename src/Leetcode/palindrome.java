package Leetcode;

public class palindrome {
    public static boolean isPalindrome(int n) {
        int OG=n;
        int reverse=0;
        while (n>0){
            reverse=reverse*10+(n%10);
            n/=10;
        }
        if (OG==reverse){
            return true;
        }
        else {
            return false;
        }
    }
    public static boolean isPalindrome(String s) {
        s=s.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
        int left =0;
        int right=s.length()-1;
        while (left<right){
            if (s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
    }
}
