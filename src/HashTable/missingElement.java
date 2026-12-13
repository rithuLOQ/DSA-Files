package HashTable;

import java.util.ArrayList;
import java.util.List;
//https://leetcode.com/problems/find-missing-elements/submissions/2093368969/?envType=daily-question&envId=2026-08-04
public class missingElement {
    public static List<Integer> findMissingElements(int[] nums) {
        int min = nums[0];
        int max = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < min){
                min = nums[i];
            }
            if (nums[i] > max){
                max = nums[i];
            }
        }

        int countLength = max - min + 1;
        int[] countSort = new int[countLength];

        for (int i = 0; i < nums.length; i++) {
            countSort[nums[i]-min]++;
        }
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < countSort.length; i++) {
            if (countSort[i] == 0){
                list.add(i + min);
            }
        }
        return list;
    }

    public static void main(String[] args) {
        int[] nums = {7,8,6,9};
        System.out.println(findMissingElements(nums));
    }
}
