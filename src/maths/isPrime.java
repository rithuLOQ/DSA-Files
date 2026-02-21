package maths;

public class isPrime {
    static boolean prime(int n){
        for (int i=2;i<=Math.sqrt(n);i++){
            if (n%i==0){
                return false;
            }
        }
        return true;
    }
    //returns the numbers that are prime and below n
    static void belowPrimes(int n){
        for (int i=2;i<n;i++){
            if (prime(i)){
                System.out.print(" "+i);
            }
        }
    }
    //returns the numbers that are prime and below n with logic and tc of n*log(n) using Sieve of Eratosthenes
    //What this method does is,
    //makes the index of factor of the iterated number in array to true because initially every value in the index will be false
    //the second for loop again reads the array and the number which are prime won't be changed to tru so the indexes which are false are primes so print those
    static void sieve(int n,boolean[] nums){
        for (int i=2;i<=n;i++){
            if (!nums[i]){
                for (int j=i*2;j<=n;j+=i){
                    nums[j]=true;
                }
            }
        }
        for (int i=2;i<=n;i++){
            if (!nums[i]){
                System.out.print(" "+i);
            }
        }
    }
    public static void main(String[] args) {
        //System.out.println(prime(9));
        int n=40;
       belowPrimes(40);
        System.out.println();
       boolean[] nums=new boolean[n+1];
       sieve(n,nums);
    }
}
