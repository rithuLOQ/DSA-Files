package Leetcode;

public class maximumSubArray {
    public static int maxSubArray(int[] nums) {
        int sum=0;
        int peak=nums[0];
        for (int i = 0; i < nums.length; i++) {
            sum+=nums[i];
            if (sum>peak){
                peak+=sum;
            }
        }
        return peak;
    }

    public static void main(String[] args) {
        int[] nums={-2,1,-3,4,-1,2,1,-5,4};
        int ans=maxSubArray(nums);
        System.out.println(ans);
    }
}
