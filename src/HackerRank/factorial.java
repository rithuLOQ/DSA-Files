package HackerRank;
//https://www.hackerrank.com/challenges/30-recursion/problem
public class factorial {
    public static int factorial(int n) {
        // Write your code here
        int f=1;
        return helper(n,f);
    }
    private static int helper(int n,int f){
        if(n==0){
            return f;
        }
        f*=n;
        return helper(n-1, f);
    }
    static int factorialSimple(int n){
        if (n<=1){
            return 1;
        }
        return n*factorialSimple(n-1);
    }

    public static void main(String[] args) {
        System.out.println(factorialSimple(5));
        System.out.println(factorial(5));
    }
}

