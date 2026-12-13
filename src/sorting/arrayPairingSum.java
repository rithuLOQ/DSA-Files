package sorting;
//https://leetcode.com/problems/array-partition/submissions/2075806782/?envType=problem-list-v2&envId=counting-sort
public class arrayPairingSum {
    public static int arrayPairSum(int[] nums) {
        if (nums==null){
            return 0;
        }
        countSort(nums);
        int count = 0;
        for (int i = 0; i < nums.length; i+=2) {
            count+=nums[i];
        }
        return count;
    }
//https://leetcode.com/problems/sort-colors/submissions/2092901099/
    private static void countSort(int[] nums) {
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

    public static void main(String[] args) {
        int result = arrayPairSum(new int[]{6,2,6,5,1,2});
        System.out.println(result);
    }
}

