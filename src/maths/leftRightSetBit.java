package maths;

public class leftRightSetBit {
    public static void main(String[] args) {
        int n=5;
        int leftAns=(n & -n);
        int rightAns=n-(n & -n);
        System.out.println(Integer.toBinaryString(n));
        System.out.println(leftAns);
        System.out.println(rightAns);
    }
}
