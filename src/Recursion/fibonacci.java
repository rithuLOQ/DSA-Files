package Recursion;
import java.math.*;
//https://leetcode.com/problems/fibonacci-number/
public class fibonacci {
    static double fibo(int n){
        if (n<2){
            return n;
        }
        //this is not a tail recursion because the tail recursion should be the last action to be done that is returning
        //the value.
        //In this case the first fibo returns the number and second fibo returns the number and finally the returned numbers where
        //added and the function returns the summed value. 
        return fibo(n-1)+fibo(n-2);
    }
    public static int fiboform(int n){
        double a= 1/Math.sqrt(5);
        double b=(1+Math.sqrt(5))/2;
        double c=Math.pow(b,n);
        double d=(1-Math.sqrt(5))/2;
        double e=Math.pow(d,n);
        double f=a*c - a*d;
        return (int)f;
    }
    public static void main(String[] args) {
        System.out.print(fiboform(100));
        System.out.println(fibo(4));
    }
}
