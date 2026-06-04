package Leetcode;

public class alternateSum {
    public int alternatingSum(int[] nums) {
        int num=0;
        for (int i=0;i< nums.length;i++){
            if (i%2==0){
                num+=nums[i];
            }
            else {
                num-=nums[i];
            }
        }
        return num;
    }
}
