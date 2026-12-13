package HashTable;

import java.util.HashMap;

public class containsDuplicate {
    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer, Integer> duplicate = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (duplicate.get(nums[i]) == null){
                duplicate.put(nums[i], i);
            }
            else {
                if (Math.abs(i - duplicate.get(nums[i])) <= k){
                    return true;
                }
                duplicate.put(nums[i], i);
            }

        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums={1,0,1,1};
        System.out.println(containsNearbyDuplicate(nums, 1));
    }
}
