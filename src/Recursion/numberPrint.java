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

    public static void main(String[] args) {
        number(0);
    }
}
