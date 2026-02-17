package maths;

public class xorA {
    public static void method1(int a){
        int ans=0;
        for (int i=1;i<=a;i++){
            ans^=i;
        }
        System.out.println(ans);
    }
    public static void method2(int a){
        if (a%4==0){
            System.out.println(a);
        }
        if (a%4==1){
            System.out.println(1);
        }
        if (a%4==2){
            System.out.println(a+1);
        }
        if (a%4==3){
            System.out.println(0);
        }

    }
    public static void findInRange(int a,int b){
        int ans=0;
        for (int i=a;i<=b;i++){
            ans^=i;
        }
        System.out.println(ans);
    }
    public static void main(String[] args) {
        int a=8;
        method1(a);
        method2(a);
        findInRange(0,8);
    }
}
