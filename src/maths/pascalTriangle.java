package maths;

public class pascalTriangle {
    public static void main(String[] args) {
        int n=5;
        int ans=1<<(n);
        int ans1= (int) Math.pow(2,n);
        System.out.println(ans);
        System.out.println(ans1);
    }
}
