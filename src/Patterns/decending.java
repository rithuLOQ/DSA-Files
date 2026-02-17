package Patterns;

import java.util.Scanner;

public class decending {
    public static void decendingMethod2(int n){
        if (n<=1){
            System.out.println("Invalid Input");
        }
        for (int i=1;i<=n;i++){
            for (int j=1;j<=n-i+1;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void playButton(){

    }

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
//        int a = scan.nextInt();
//        decendingMethod2(a);
    }
}
