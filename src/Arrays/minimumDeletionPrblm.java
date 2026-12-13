package Arrays;
//https://leetcode.com/problems/removing-minimum-and-maximum-from-array/submissions/2124674423/?envType=daily-question&envId=2026-08-30
public class minimumDeletionPrblm {
    public static int minimumDeletions(int[] nums) {
        int min = 0;
        int max = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[min] > nums[i]){
                min = i;
            }
            if (nums[max] < nums[i]){
                max = i;
            }
        }
        int n = nums.length;
        int i = Math.min(min, max);
        int j = Math.max(min, max);
        int cost1 = j + 1;
        int cost2 = n - i;
        int cost3 = (i + 1) + (n - j);
        int ans = Math.min(cost1, cost2);
        return Math.min(ans, cost3);
    }

    public static void main(String[] args) {
        int[] arr = {2,10,7,5,4,1,8,6};
        System.out.println(minimumDeletions(arr));
    }
}
