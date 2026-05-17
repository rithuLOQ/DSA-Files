package Recursion;

public class numberPrint {
    static void number(int n){
        if (n>5){
            return;
        }
        System.out.println(n);
        //this is the perfect example of tail recursion
        number(n+1);
    }
    //1 to n
    static void belowNumber(int n){
        if (n==0) {
            return;
        }
        belowNumber(n-1);
        System.out.println(n);
    }
    //n to 1
    static void belowNumber1(int n){
        if (n==0) {
            return;
        }
        System.out.println(n);
        belowNumber1(n-1);
    }
    //from n to 0 to n
    static void belowNumber3(int n){
        if (n<=-1) {
            return;
        }
        System.out.println(n);
        belowNumber3(n-1);
        System.out.println(n);
    }
    public static void main(String[] args) {
        //number(0);
//        belowNumber(5);
//        System.out.println();
//        belowNumber1(5);
//        System.out.println();
        belowNumber3(5);
    }
}
