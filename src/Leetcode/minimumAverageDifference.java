package Leetcode;

public class minimumAverageDifference {
    public static double minimumAverageDifference1(int[] nums) {
        double totalAvg = 0;
        int sum =  0;
        int totalSum = 0;
        for (int i = 0; i < nums.length; i++) {
            totalSum += nums[i];
        }
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            totalSum -= nums[i];
            int FirstAvg = sum / (i + 1);
            int SecondAvg;
            if (i == nums.length - 1){
                SecondAvg = 0;
            }
            else {
                SecondAvg = totalSum / (nums.length - i - 1);
            }
            int diff = Math.abs(FirstAvg - SecondAvg);
            totalAvg = totalAvg + ((diff - totalAvg) / (i + 1));
        }
        return totalAvg;
    }

    public static int minimumAverageDifference2(int[] nums) {
        long minimumAvg = Integer.MAX_VALUE;
        long minIndex = 0;
        long sum =  0;
        long totalSum = 0;
        for (int i = 0; i < nums.length; i++) {
            totalSum += nums[i];
        }
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            totalSum -= nums[i];
            long FirstAvg = sum / (i + 1);
            long SecondAvg;
            if (i == nums.length - 1){
                SecondAvg = 0;
            }
            else {
                SecondAvg = totalSum / (nums.length - i - 1);
            }
            long diff = Math.abs(FirstAvg - SecondAvg);
            if (diff < minimumAvg){
                minimumAvg = diff;
                minIndex = i;
            }
        }
        return (int) minIndex;
    }


    public static void main(String[] args) {
        System.out.println(minimumAverageDifference2(new int[]{2,5,3,9,5,3}));
    }
}
