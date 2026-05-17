package Leetcode.examDays;
//https://leetcode.com/problems/number-complement/description/
public class complement {
    public static int findComplement(int num) {
        int mask = (Integer.highestOneBit(num) << 1) - 1;
        return num ^ mask;
    }
    public static void main(String[] args) {
        System.out.println(findComplement(0));
    }
}
