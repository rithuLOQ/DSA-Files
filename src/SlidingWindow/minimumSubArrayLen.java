package SlidingWindow;
//https://leetcode.com/problems/minimum-size-subarray-sum/?envType=problem-list-v2&envId=d515v6rd
public class minimumSubArrayLen {
    public int minSubArrayLen(int target, int[] nums){
        int minLength = Integer.MAX_VALUE;
        int currentSum = 0;
        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            currentSum += nums[right];
            while (currentSum >= target){
                minLength = Math.min(minLength, right - left + 1);
                currentSum -= nums[left];
                left++;
            }
        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }
}
