package Leetcode;
//https://leetcode.com/problems/smallest-stable-index-i/submissions/2130305395/?envType=daily-question&envId=2026-09-04
//https://leetcode.com/problems/smallest-stable-index-ii/submissions/2131625768/?envType=daily-question&envId=2026-09-05
public class stableIndex {
    public static int firstStableIndex(int[] nums, int k) {
        int[] minVals = new int[nums.length];
        minVals[minVals.length - 1] = nums[nums.length - 1];
        for (int i = nums.length - 2; i >= 0 ; i--) {
            minVals[i] = Math.min(nums[i], minVals[i+1]);
        }
        int maxVal = nums[0];
        for (int i = 0; i < nums.length; i++){
             maxVal = Math.max(maxVal, nums[i]);
            int inStable = maxVal - minVals[i];
            if (inStable <= k){
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        System.out.println(firstStableIndex(new int[]{5, 0, 1, 4}, 3));
    }
}
