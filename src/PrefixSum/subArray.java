package PrefixSum;

public class subArray{
    public static int subarraySum(int[] nums, int k) {
        for (int i = 1; i < nums.length; i++) {
            nums[i]=nums[i-1]+nums[i];
        }
        int count=0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i]==k){
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(subarraySum(new int[]{1,1,1},2));
    }
}
