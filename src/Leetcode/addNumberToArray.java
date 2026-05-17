package Leetcode;
import java.util.*;
public class addNumberToArray {
    public static List<Integer> addToArrayForm(int[] num, int k) {
//        List<Integer> addedList=new ArrayList<>();
//        long n=0;
//        for (int i=0;i<num.length;i++){
//            n=(n*10)+num[i];
//        }
//        n=n+k;
//        while (n>0){
//            addedList.addFirst((int) n%10);
//            n/=10;
//        }
//        return addedList;
        List<Integer> result=new ArrayList<>();
        int i=num.length-1;
        while (i>=0 || k>0){
            if(i>=0){
                k+=num[i];
            }
            result.add(k%10);
            k/=10;
            i--;
        }
        Collections.reverse(result);
        return result;
    }

    public static void main(String[] args) {
        int[] num={1,2,3};
        int n=0;
        for (int i=0;i<num.length;i++){
            n=(n*10)+num[i];
        }
        System.out.println(n);
        int[] num1={9,9,9,9,9,9,9,9,9,9};
        int k=1;
        List<Integer> newing= addToArrayForm(num1,k);
        System.out.println(newing);
    }

}
