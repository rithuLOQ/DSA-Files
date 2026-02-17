package Leetcode.BinarySearch;
//https://leetcode.com/problems/search-insert-position/submissions/1919786148/?envType=study-plan-v2&envId=binary-search
public class searchInsertBS {
    public static int searchInsert(int[] nums, int target) {
        int start=0;
        int end=nums.length-1;
        if (target>nums[nums.length-1]){
            return nums.length;
        }
        if (target>nums[0] && target<nums[nums.length-1]){
            while (start<=end){
                int mid=start+(end-start)/2;
                if (nums[mid]<target){
                    start=mid+1;
                }
                else if (nums[mid]>target){
                    end=mid-1;
                }
                else {
                    return mid;
                }
            }
            return start;
        }
        return 0;
    }

    public static void main(String[] args) {
        int[] arr={2,7,8,9,10};
        int target=9;
        System.out.println(searchInsert(arr,target));
    }
}
