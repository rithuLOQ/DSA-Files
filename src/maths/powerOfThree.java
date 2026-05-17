package maths;
//https://leetcode.com/problems/power-of-three/
public class powerOfThree {
    public static boolean isPowerOfThree(int n) {
        if (n<=0){
            return false;
        }
        while (n%3==0){
            n/=3;
        }
        //this condition is applied because even 1 is also a power of 3 which is 3 power 0
        //Also every number that is divisible by 3 will finally be 1 after doing n/=3 until the loop breaks
        return n==1;
    }

    public static void main(String[] args) {
        System.out.println(isPowerOfThree(9));
    }
}
