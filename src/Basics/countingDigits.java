package Basics;

public class countingDigits {
    int logMethod(int n){
        return (int) Math.log10(n) + 1;
    }
    int count(int n){
        int count = 0;
        while (n > 0){
            n /= 10;
            count++;
        }
        return count;
    }
    public static void main(String[] args) {
        countingDigits cd = new countingDigits();
        System.out.println(cd.logMethod(145) + " " + cd.count(145));
    }
}
