package Recursion;

public class powerOfN {
    public double myPow(int x, int N){
        long n = N;
        if (n < 0){
            return 1.0 / helper(x, n);
        }
        return helper(x, n);
    }

    private double helper(int x, long n) {
        if (n == 0){
            return 1.0;
        }
        double half = helper(x, n / 2);
        if (n % 2 == 0){
            return half * half;
        }
        else {
            return half * half * x;
        }
    }

}
