package Leetcode.BinarySearch;
//https://leetcode.com/problems/sqrtx/submissions/1934881191/
public class squareRoot {
    public static int mySqrt(int x) {
        long start=1;
        long end=x;
        while (start<=end){
            long mid=start+(end-start)/2;
            if (mid*mid<x){
                start=mid+1;
            } else if (mid*mid>x) {
                end=mid-1;
            }
            else {
                return (int)mid;
            }
        }
        return (int)end;
    }
    //https://leetcode.com/problems/valid-perfect-square/submissions/1934937009/
    public boolean isPerfectSquare(int x) {
        int start=1;
        int end=x;
        while (start<=end){
            int mid=start+(end-start)/2;
            if (mid*mid<x){
                start=mid+1;
            } else if (mid*mid>x) {
                end=mid-1;
            }
            else {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int x=8;
        System.out.println(mySqrt(2147395599));

    }
}
