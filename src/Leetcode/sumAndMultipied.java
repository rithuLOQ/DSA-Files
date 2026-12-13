package Leetcode;

public class sumAndMultipied {
    public static long sumAndMultiply(int n) {
        long x=0;
        int num=n;
        while (num!=0){
            int temp=num%10;
            if (temp!=0){
                x=x*10+temp;
            }
            num=num/10;
        }
        int count=0;
        long newNum=0;
        while (x!=0){
            int temp=(int)x%10;
            newNum=newNum*10+temp;
            count+=temp;
            x/=10;
        }
        return newNum*count;
    }

    public static void main(String[] args) {
        System.out.println(sumAndMultiply(1000));
    }
}
