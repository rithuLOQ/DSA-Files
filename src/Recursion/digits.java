package Recursion;

public class digits {
    //sum of digits of number
    static int sumDigits(int n){
        if(n<=0){
            return 0;
        }
        return sumDigits(n/10)+(n%10);
    }
    //products of digits of numbers
    static int prod(int n){
        //Here we use n%10==n instead of n<=0 because whenever n<=0 then the number will bw mulitplied with zero
        //Hence the multiplication will endup in 0
        if (n%10==n){
            return n;
        }
        return prod(n/10)*(n%10);
    }
    //reverse a number
    static void reverseNum(int n){
        if (n<=0){
            return;
        }
        System.out.print(n%10);
        reverseNum(n/10);
    }
    //Using External variable
    static int sum=0;
    static void reverseNum1(int n){
        if (n<=0){
            return;
        }
        int rem=n%10;
        sum=(sum*10)+rem;
        reverseNum1(n/10);
    }

    // This apporach is by kunal
    static int reverseNum3(int n){
        //as we know that this gives the number of digits
        int digits=(int) Math.log10(n)+1;
        return helper(n,digits);
    }
    private static int helper(int n, int arg){
        if (n<=0){
            return 0;
        }
        return  (int) ((n%10)*Math.pow(10,arg-1)+ helper(n/10,arg-1));
    }
    public static void main(String[] args) {
        System.out.println(reverseNum3(1342));
    }
}
