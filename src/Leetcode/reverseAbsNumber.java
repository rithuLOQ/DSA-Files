package Leetcode;

public class reverseAbsNumber {
    public static int mirrorDistance(int n) {
        int val=n;
        int reverseNum=0;
        while(n>0){
            reverseNum=reverseNum*10;
            reverseNum+=n%10;
            n=n/10;

        }
        int newReverseNum=val-reverseNum;
        if (newReverseNum<0){
            return newReverseNum*-1;
        }
        return newReverseNum;
    }

    public static void main(String[] args) {
        System.out.println(mirrorDistance(25));
    }
}
