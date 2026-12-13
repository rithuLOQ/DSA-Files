package Leetcode;

public class GCDofOddEven {
    public static int gcdOfOddEvenSums(int n) {
        int odd=0;
        int even=0;
        for (int i = 0; i < n*2; i++) {
            if (i%2==0){
                even+=i;
            }
            else {
                odd+=i;
            }
        }
        return gcd(odd, even);
    }
    private static int gcd(int a, int b){
        a = Math.abs(a);
        b = Math.abs(b);
        //applied euclidean gcd algorithm
        while (b != 0) {
            int temp = b;
            b = a % b; // Remainder becomes the new 'b'
            a = temp;  // Old 'b' becomes the new 'a'
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println(gcdOfOddEvenSums(5));
    }
}
