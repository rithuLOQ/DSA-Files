package maths;

public class sqrt {
    public static void sqroot(int n,int p){
        double start=0;
        double root=n;
        while(start<=root){
            double mid=start+(root-start)/2;
            if (mid*mid==n){
                System.out.println(mid);
            }
            if (mid*mid<n){
                start=mid+1;
            }
            else {
                root=mid-1;
            }
        }
        double incr=0.1;
        for (int i=0;i<p;i++){
            while (root*root<=n){
                root+=incr;
            }
            root-=incr;
            incr/=10;
        }
        System.out.println(root);
    }
    public static int sqroot1(int n,int p){
        double start=0;
        double root=n;
        while(start<=root){
            double mid=start+(root-start)/2;
            if (mid*mid==n){
                return (int)mid;
            }
            if (mid*mid<n){
                start=mid+1;
            }
            else {
                root=mid-1;
            }
        }
        double incr=0.1;
        for (int i=0;i<p;i++){
            while (root*root<=n){
                root+=incr;
            }
            root-=incr;
            incr/=10;
        }
        return (int)root;
    }
    public static double newtonSQRT(int n){
        double x=n;
        double root;
        while (true){
            root=0.5*(x+(n/x));
            if (Math.abs(root-x)<1){
               return root;
            }
            x=root;
        }
    }
    public static void main(String[] args) {
        sqroot(40,5);
        System.out.println(newtonSQRT(40));
    }
}
