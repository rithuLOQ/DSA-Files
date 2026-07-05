package Leetcode;
//https://leetcode.com/problems/remove-element/submissions/2032764511/?envType=problem-list-v2&envId=array
public class removeVal {
    public static int removeElement(int[] nums, int val) {
        // 1. Create a temporary array to hold elements that do NOT match 'val'
        int[] newArr = new int[nums.length];
        int index = 0;
        int count = 0;

        // 2. First pass: Filter out the target 'val'
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == val) {
                count++; // Track how many times 'val' appears
            } else {
                newArr[index] = nums[i]; // Copy valid element to temp array
                index++;
            }
        }

        // 3. Second pass: Copy ONLY the valid elements back into the original array
        // (Fix: Loop up to 'index' instead of 'nums.length' to avoid copying default 0s)
        for (int i = 0; i < index; i++) {
            nums[i] = newArr[i];
        }

        // 4. Return the new length of the modified array
        return nums.length - count;
    }

    public static void main(String[] args) {
        int[] nums={0,1,2,2,3,0,4,2};
        int val=2;
        System.out.println(removeElement(nums,val));
    }
}
