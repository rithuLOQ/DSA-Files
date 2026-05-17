package maths;
//https://leetcode.com/problems/power-of-two/submissions/1932307763/
public class powerOfTwo {
    public static void RS(int n){
        int count=0;
        while (n>0){
            count+=n&1;
            n=n>>1;
        }
        if (count==1){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
    }
    public static void kunal(int n){
        boolean n1=(n & (n-1))==0;
        System.out.println(n1);
    }
    public static void main(String[] args) {
        int n=32;
        RS(n);
        kunal(n);
    }
}
