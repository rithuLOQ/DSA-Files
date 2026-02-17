package maths;

public class noOfSetBits {
    public static void main(String[] args) {
        int n=9;
        int count=0;
        while (n>0){
            count++;
            n = n & (n-1);
        }
        System.out.println(count);
    }
}
