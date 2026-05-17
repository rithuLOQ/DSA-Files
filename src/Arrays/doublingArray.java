package Arrays;

import java.util.Arrays;
//https://leetcode.com/problems/concatenation-of-array/submissions/1933397845/
public class doublingArray {
    public static int[] getConcatenation(int[] nums) {
        int[] ans=new int[2*nums.length];
        for (int i = 0; i < nums.length; i++) {
            ans[i]=nums[i];
        }
        for (int j = ans.length/2; j < ans.length; j++) {
            ans[j]=nums[j%nums.length];
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] num={1,3,2,1};
        System.out.println(Arrays.toString(getConcatenation(num)));
    }
}
