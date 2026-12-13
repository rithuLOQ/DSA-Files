package BinarySearch;

public class searchPosition {
    public int searchInsert(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;
        while (start <= end){
            int mid = start + (end - start) / 2;
            if (nums[mid] > target){
                end = mid - 1;
            } else if (nums[mid] == target) {
                return mid;
            } else {
                start = mid + 1;
            }
        }
        return start;
    }

    public static void main(String[] args) {
        searchPosition sp = new searchPosition();
        System.out.println(sp.searchInsert(new int[]{1,3,5,6}, 5));
    }
}
