package Leetcode;
//https://leetcode.com/problems/sort-colors/
public class sortColours {
    public void sortColors(int[] nums) {
        int min = nums[0];
        int max = nums[0];

        for (int num : nums) {
            if (num < min) min = num;
            if (num > max) max = num;
        }

        int range = max - min + 1;
        int[] countArr = new int[range];

        for (int num : nums) {
            countArr[num - min]++;
        }

        int index = 0;
        for (int i = 0; i < countArr.length; i++) {
            while (countArr[i] > 0) {
                nums[index] = i + min;
                countArr[i]--;
                index++;
            }
        }
    }
}
