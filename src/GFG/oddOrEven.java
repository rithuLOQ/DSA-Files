package GFG;

import java.util.ArrayList;
import java.util.List;

import static java.lang.Math.min;
import static java.lang.Math.pow;

public class oddOrEven {
    static boolean isEven(int n) {
        // code here
        if(n%2!=0){
            return false;
        }
        return true;
    }
    static long getLastDigit(String a, String b) {
        // code here
        int a1=Integer.parseInt(a);
        int b1=Integer.parseInt(b);
        long c1= (long) Math.pow(a1,b1);
        //Method 1
//        c1=c1%10;
//        return c1;
        String c2=String.valueOf(c1);
        c1=Integer.parseInt(String.valueOf(c2.charAt(c2.length()-1)));
        return c1;
    }
    //https://www.geeksforgeeks.org/problems/count-digits5716/1
    //counts the number of digits inside the number perfectly divides the number
    static int evenlyDivides(int n) {
        // code here
        int real=n;
        int count=0;
        while (n>0){
            int temp=n%10;
            if(temp==0){
                count=count;
            } else if (real%temp==0){
                count++;
            }
            n=n/10;
        }
        return count;
    }
    //https://www.geeksforgeeks.org/problems/power-of-numbers-1587115620/1
    public static int reverseExponentiation(int n) {
        // code here
        int n1=reverseDigits(n);
        n1= (int) Math.pow(n,n1);
        return n1;
    }
    //https://www.geeksforgeeks.org/problems/reverse-digit0316/1
    public static int reverseDigits(int n) {
        // Code here
        String n1=String.valueOf(n);
        String n2="";
        for (int j=n1.length()-1;j>=0;j--){
            n2=n2+n1.charAt(j);
        }
        return Integer.parseInt(n2);
    }

    public static int gcd(int a, int b) {
        // code here
        a = Math.abs(a);
        b = Math.abs(b);
        //applied euclidean gcd algorithm
        while (b != 0) {
            int temp = b;
            b = a % b; // Remainder becomes the new 'b'
            a = temp;  // Old 'b' becomes the new 'a'
        }
        return a;
        //Method with less time complexity
//        int gcd=0;
//        if (a%Math.min(a,b)==0 && b%Math.min(a,b)==0){
//            return min(a,b);
//        }
//        for (int i=1;i<=min(a,b)/2;i++){
//            if (a%i==0 && b%i==0){
//                gcd=i;
//            }
//        }
//        return gcd;
    }
    //https://www.naukri.com/code360/problems/print-all-divisors-of-a-number_1164188?leftPanelTabValue=SUBMISSION
    public static List<Integer> printDivisors(int n) {
        // Write your code here
        List<Integer> arr=new ArrayList<>();
        for (int i=1;i<=n/2;i++){
            if (n%i==0){
                arr.add(i);
            }
        }
        arr.add(n);
        return arr;
    }
    //https://www.geeksforgeeks.org/problems/prime-number2314/1
    static boolean isPrime(int n) {
        // code here
        if(n==0 || n==1){
            return false;
        }
        for (int i=2;i<n;i++){
            if (n%i==0){
                return false;
            }
        }
        return true;
    }
    //https://www.geeksforgeeks.org/problems/armstrong-numbers2727/1
    static boolean armstrongNumber(int n) {
        // code here
        int original=n;
        int i=0;
        while (n>0){
            int temp=n%10;
            i=(temp*temp*temp)+i;
            n=n/10;
        }
        if (original==i){
            return true;
        }
        return false;
    }
    //https://www.geeksforgeeks.org/problems/palindrome0746/1
    public static boolean isPalindrome(int n) {
        // code here
        String n1=String.valueOf(n);
        String n2="";
        for (int j=n1.length()-1;j>=0;j--){
            n2=n2+n1.charAt(j);
        }
        if (Integer.parseInt(n1)==Integer.parseInt(n2)){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
//        System.out.println(getLastDigit("4","2"));
//        System.out.println(evenlyDivides(20));
//        System.out.println(reverseDigits(3));
//        System.out.println(reverseExponentiation(13));
//        System.out.println(gcd(6,12));
//        System.out.println(printDivisors(4));
//        System.out.println(isPrime(49));
//        System.out.println(armstrongNumber(02));
        System.out.println(isPalindrome(123));

    }
}
