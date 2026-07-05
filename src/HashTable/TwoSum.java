package HashTable;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> maps=new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement=target-nums[i];
            if (maps.containsKey(complement)){
                return new int[]{maps.get(complement),i};
            }
            maps.put(nums[i],i);
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        int[] arr={3,2,4};
        int[] result=twoSum(arr, 6);
        System.out.println(Arrays.toString(result));
    }
}
