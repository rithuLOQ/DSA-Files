package maths;

public class factors {
    public static void factors1(int n){
        for (int i=1;i*i<=n;i++){
            if (n%i==0){
                if (n/i==i){
                    System.out.println(i);
                }
                else {
                    System.out.println(i+" "+n/i);
                }
            }
        }
    }

    public static void main(String[] args) {
        factors1(20);
    }
}
