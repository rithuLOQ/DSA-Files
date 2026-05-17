package maths;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class factors {
    //the factor of the numbers will be repeated like 5*4=20 and 4*5=20 so to avoid that were stopping the loop from 1 to sqrt of n
    // and to print the remaining factors after the sqrt on n, we use n/i to print the remaining
    public static void factors1(int n){
        for (int i=1;i*i<=n;i++){
            if (n%i==0){
                //This if statement is to avoid repeatation if numbers if n=36 then the program prints 6 6 so to print the 6 one time we use this
                if (n/i==i){
                    System.out.println(i);
                }
                else {
                    System.out.println(i+" "+n/i);
                }
            }
        }
    }
    public static void factorsSorted(int n){
        ArrayList<Integer> numbers=new ArrayList<>();
        for (int i=1;i*i<=n;i++){
            if (n%i==0){
                //This if statement is to avoid repeatation if numbers if n=36 then the program prints 6 6 so to print the 6 one time we use this
                if (n/i==i){
                    numbers.add(i);
                }
                else {
                    numbers.add(i);
                    numbers.add(n/i);
                }
            }
        }
        //Collections.sort(numbers);
        System.out.println(numbers.toString());
    }
    // both time and space with be O(sqrt(n)) by kunal
    static void factors3(int n) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 1; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                if (n/i == i) {
                    System.out.print(i + " ");
                }else {
                    //the numbers that will be smaller will be printed
                    System.out.print(i + " ");
                    //followed by the numbers that are larger for example in 1 * 20. the 1 is printed and 20 is stored in list
                    list.add(n/i);
                }
            }
        }
        //here were reversing the array because the largest number will be at 1st index that is the numbers in the array will be in decending order
        // refer note for further details
        for (int i = list.size() - 1; i >= 0; i--) {
            System.out.print(list.get(i) + " ");
        }
    }

    public static void main(String[] args) {
        factorsSorted(20);
        factors3(20);
    }
}
