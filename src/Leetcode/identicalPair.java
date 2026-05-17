package Leetcode;
//https://leetcode.com/problems/number-of-good-pairs/submissions/1940531451/
public class identicalPair {
    public static int numIdenticalPairs(int[] nums) {
        int count=0;
        for (int i=0;i<nums.length;i++){
            for (int j=i+1;j<nums.length;j++){
                if (nums[i]==nums[j]){
                    count++;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums={1,1,1,1};
        System.out.println(numIdenticalPairs(nums));
    }
}
