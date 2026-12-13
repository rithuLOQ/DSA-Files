package HashTable;

import java.util.ArrayList;
import java.util.HashMap;

public class largestKInteger {
    public static int largestInteger(int[] nums, int k) {
        HashMap<Integer,Integer> count = new HashMap<>();
        for (int i = 0; i < nums.length - k + 1; i++) {
            for (int j = i; j < k+i; j++) {
                boolean alreadyCountedInWindow = false;
                for (int m = i; m < j; m++) {
                    if (nums[m] == nums[j]) {
                        alreadyCountedInWindow = true;
                        break;
                    }
                }

                if (!alreadyCountedInWindow) {
                    count.put(nums[j], count.getOrDefault(nums[j], 0) + 1);
                }
            }
        }

        ArrayList<Integer> list = new ArrayList<>();
        for (int num : count.keySet()) {
            if (count.get(num) == 1) {
                list.add(num);
            }
        }

        int max = -1;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i)>max){
                max = list.get(i);
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] nums = {0,0};
        int k = 1;
        System.out.println(largestInteger(nums, k));
    }
}
