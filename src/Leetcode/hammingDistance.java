package Leetcode;
//https://leetcode.com/problems/hamming-distance/submissions/1937359569/
public class hammingDistance {
    public static int hammingDistance(int x, int y) {
        int num=x^y;
        int count=0;
        while (num>0){
            int n=num&1;
            if (n==1){
                count++;
            }
            num=num>>1;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(hammingDistance(3,1));
    }
}
