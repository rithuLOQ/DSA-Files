package sorting;

public class maxGap {
    public static int maximumGap(int[] nums) {
        selectionSort(nums);
        int maxGap = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i+1]-nums[i] > maxGap){
                maxGap = nums[i+1] - nums[i];
            }
        }
        return maxGap;
    }

    private static void selectionSort(int[] nums){
        for (int i = 0; i < nums.length; i++) {
            int limit = nums.length - i - 1;
            int max = max(nums, 0, limit);
            swap(nums, max, limit);
        }
    }

    private static int max(int[] nums, int start, int end) {
        int max = 0;
        for (int j = start; j <= end; j++) {
            if (nums[j] > nums[max]){
                max = j;
            }
        }
        return max;
    }

    private static void swap(int[] nums, int j, int i) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {
        int ans = maximumGap(new int[] {3,6,9,1});
        System.out.println(ans);
    }
}
