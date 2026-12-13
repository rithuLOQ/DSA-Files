package Patterns;

import java.util.Scanner;

public class decending {
    public static void decendingMethod2(int n){
        if (n<=1){
            System.out.println("Invalid Input");
        }
        for (int i=1;i<=n;i++){
            for (int j = 1; j < i; j++) {
                System.out.print(" ");
            }
            for (int j=1;j<=n-i+1;j++){
                System.out.print("*  ");
            }
            System.out.println();
        }
    }
    public static void playButton(int n){
        for (int i = 0; i < 2 * n; i++) {
            if (i > n - 1){
                for (int j = 0; j < 2 * n - i - 1; j++) {
                    System.out.print("* ");
                }
                System.out.println();
            }
            else {
                for (int j = 0; j <= i; j++) {
                    System.out.print("* ");
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        playButton(100);
    }
}
