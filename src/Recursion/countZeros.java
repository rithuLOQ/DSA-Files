package Recursion;

public class countZeros {
    static int countingZeros(int n){
        int c=0;
        return helper(n,c);
    }
    private static int helper(int n,int c){
        if(n>0) {
            if (n % 10 == 0) {
                c += 1;
                return helper(n / 10, c);
            } else {
                return helper(n / 10, c);
            }
        }
        else {
            return c;
        }
    }
    public static void main(String[] args) {
        int n=45;
        System.out.print(countingZeros(n));
    }
}
