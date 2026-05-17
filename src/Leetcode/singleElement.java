package Leetcode;
//https://leetcode.com/problems/single-number/
//https://leetcode.com/problems/single-element-in-a-sorted-array/submissions/1934955554/
public class singleElement {
    public static int singleNumber(int[] nums) {
        int xor=0;
        for (int i=0;i<nums.length;i++){
            xor^=nums[i];
        }
        return xor;
    }

    public static void main(String[] args) {
        int[] nums={1};
        System.out.println(singleNumber(nums));
    }
}
