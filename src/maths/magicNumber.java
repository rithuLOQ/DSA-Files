package maths;

import java.util.Scanner;

public class magicNumber {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int ans=0;
        int base =5;
        while (n>0){
            int last = n&1;
            n=n>>1;
            ans=ans+(last*base);
            base=base*5;
        }
        System.out.print(ans);
    }
}
