package Basics;

import java.util.ArrayList;
import java.util.List;

public class AllFactors {
    void allFactors(int n){
        //First set of elements
        List<Integer> first = new ArrayList<>();
        //Second set of elements
        List<Integer> second = new ArrayList<>();
        for (int i = 1; i * i < n; i++) {
            if (n % i == 0){
                //In the A x B = C. adding A in the first array
                first.add(i);
                //If statement because to ignore print two tyms of same number for example 6 x 6 = 36. were 6 should be printed only once
                if ((n/i) != i){
                    //adding B in the second array. just to make it organized when we print the result
                    second.add(n/i);
                }
            }
        }
        System.out.print(first);
        System.out.println(second.reversed());
    }

    public static void main(String[] args) {
        AllFactors af = new AllFactors();
        af.allFactors(36);
    }
}
