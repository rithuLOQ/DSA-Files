package maths;
//https://leetcode.com/problems/number-of-1-bits/submissions/1933377896/?envType=problem-list-v2&envId=oizxjoit
//PG 45 and 46L
public class noOfSetBits {
    public static void main(String[] args) {
        int n=9;
        int count=0;
        while (n>0){
            count++;
            //since n&(n-1) produces the deletion of each ones from the binary representation of number.
            n = n & (n-1);
        }
        System.out.println(count);
        System.out.println(8&7);
    }
}
