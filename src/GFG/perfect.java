package GFG;

public class perfect {
    static boolean isPerfect(int n) {
        // code here
        int sum=1;
        for (int i=2;i*i<n;i++){
            if (n%i==0){
                sum=i+sum;
                if (i*i!=n){
                    sum=sum+(n/i);
                }
            }
        }
        return sum==n;
        //More time complexity
//        int original=n;
//        int num=0;
//        for (int i=1;i<=n/2;i++){
//            if (n%i==0){
//                num=num+i;
//            }
//        }
//        return num==original;
    }

    public static void main(String[] args) {
        System.out.println(isPerfect(6));
    }
}
