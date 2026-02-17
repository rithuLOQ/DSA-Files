package GFG;

public class sqrt {
    //https://www.geeksforgeeks.org/problems/square-root/1
    //Using binary search
    public static int sqroot(int num){
        int start=0;
        int end=num;
        while (start<=end){
            int mid=start+(end-start)/2;
            if (mid*mid<num){
                start=mid+1;
            }
            else if (mid*mid>num){
                end=mid-1;
            }
            else {
                return mid;
            }
        }
        return end;
    }
    public static void main(String[] args) {
        System.out.println(sqroot(11));
    }
}
