package maths;
//https://leetcode.com/problems/power-of-four/submissions/1932318721/
public class powerOfFour {
    static boolean powerOfFour(int n){
        if (n>0&&(n&(n-1))==0){
            int count=0;
            while (n>0){
                n=n>>1;
                count++;
            }
            if ((count+1)%2==0){
                return true;
            }
        }
        return false;
    }
    //LeetCode Solution
    public boolean isPowerOfFour(int n) {
        if (n<=0) return false;
        while (n%4==0){
            n /= 4;
        }
        return n == 1;
    }
    public static void main(String[] args) {
        System.out.println(powerOfFour(5));
    }
}
