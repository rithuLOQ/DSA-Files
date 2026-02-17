package maths;

import java.util.Scanner;

public class binaryDigits {
    public static int noOfDigits(int n){
        int count=0;
        while (n>0){
            count++;
            n=n>>1;
        }
        return count;
    }
    public static int noOfDigitsLOG(int n,int b){
        //formula for finding the number of digits in base b of no. of n
        int ans = (int)(Math.log(n) /Math.log(b)) +1;
        return ans;
    }
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println(noOfDigits(6));
    }
}
