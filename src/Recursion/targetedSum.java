package Recursion;
//https://leetcode.com/problems/target-sum/description/
public class targetedSum {
    public int findTargetSumWays(int[] nums, int target) {
        return countWays(nums, target, 0, 0);
    }

    private int countWays(int[] nums, int target, int index, int currentSum) {
        if (index == nums.length){
            if (currentSum == target){
                return 1;
            }
            else{
                return 0;
            }
        }

        int addWays = countWays(nums, target, index+1, currentSum + nums[index]);
        int subtractWays = countWays(nums, target, index+1, currentSum - nums[index]);
        return addWays + subtractWays;
    }

    public static void main(String[] args) {

    }
}
