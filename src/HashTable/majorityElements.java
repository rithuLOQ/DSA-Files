package HashTable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class majorityElements {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int majorityCount = nums.length / 2;
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
            if (map.get(num) > majorityCount) {
                List<Integer> list = new ArrayList<>();
                return num;
            }
        }
        return -1;
    }
}
