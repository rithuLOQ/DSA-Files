package Arrays;

import java.util.Arrays;
//https://leetcode.com/problems/running-sum-of-1d-array/submissions/1933403140/
public class sumArray {
    public static int[] runningSum(int[] nums) {
        int[] ans=new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            if (i==0){
                ans[i]=nums[i];
            }
            else {
                ans[i] = nums[i] + ans[i - 1];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums={1,1,1,1,1};
        nums=runningSum(nums);
        System.out.println(Arrays.toString(nums));
    }
}
