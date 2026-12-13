package Leetcode;

import java.util.ArrayList;
import java.util.Arrays;
//https://leetcode.com/problems/count-primes/submissions/2063234474/
public class countPrime {
    //counts the primes less than N
    public static int countPrimesLessThanN(int n) {
        if (n < 2){
            return 0;
        }
        boolean[] isPrime=new boolean[n];
        for (int i = 2; i < n; i++) {
            isPrime[i]=true;
        }
        for (int i = 2; i * i < n; i++) {
            if (isPrime[i]){
                for (int j = i * i; j < n ; j+=i) {
                    isPrime[j]=false;
                }
            }
        }
        int count = 0;
        //since 0 and 1 is not a prime we will ignore those to reduce the number of iterations
        for (int i = 2; i < isPrime.length; i++) {
            if (isPrime[i]){
                count++;
            }
        }
        return count;
    }

    //counts less than and equal to n
    public static int countPrimes(int n) {
        if (n < 2){
            return 0;
        }
        boolean[] isPrime=new boolean[n+1];
        for (int i = 2; i <= n; i++) {
            isPrime[i]=true;
        }
        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]){
                for (int j = i * i; j <= n ; j+=i) {
                    isPrime[j]=false;
                }
            }
        }
        int count = 0;
        //since 0 and 1 is not a prime we will ignore those to reduce the number of iterations
        for (int i = 2; i <= n; i++) {
            if (isPrime[i]){
                count++;
            }
        }
        return count;
    }

    //Reduces the time to initializes the array to true once again after declared.
    public static int countPrimesMethod2(int n) {
        if (n < 2){
            return 0;
        }
        boolean[] isNotPrime=new boolean[n+1];
        for (int i = 2; i * i <= n; i++) {
            if (!isNotPrime[i]){
                for (int j = i * i; j <= n ; j+=i) {
                    isNotPrime[j]=true;
                }
            }
        }
        int count = 0;
        //since 0 and 1 is not a prime. but since we knew it and its not counted let it be false(actually it should be true. here it is unnecessary)
        //we will ignore those to reduce the number of iterations
        for (int i = 2; i < isNotPrime.length; i++) {
            if (!isNotPrime[i]){
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countPrimes(10));
    }
}
