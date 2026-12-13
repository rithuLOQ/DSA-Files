package SlidingWindow;

public class maxAvg {
    public static double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        if (n < k){
            return -1;
        }
        double sums = 0;
        for (int i = 0; i < k; i++) {
            sums += nums[i];
        }
        double max_avg = sums / k;

        double window = max_avg;
        for (int i = k; i < nums.length; i++) {
            sums = sums + nums[i] - nums[i-k];
            max_avg = Math.max(sums/k , max_avg);
        }
        return max_avg;
    }
    public static void main(String[] args) {
        int[] nums = {1,12,-5,-6,50,3};
        System.out.println(findMaxAverage(nums, 4));

    }
}
