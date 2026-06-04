package Leetcode;

import java.util.ArrayList;
import java.util.List;

public class threeSumPrblm {
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> answer=new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            for (int j = i+1; j < nums.length; j++) {
                for (int k = j+1; k < nums.length; k++) {
                    if (nums[i]+nums[j]+nums[k]==0){
                        List<Integer> temp=new ArrayList<>();
                        temp.add(nums[i]);
                        temp.add(nums[j]);
                        temp.add(nums[k]);
                        answer.add(temp);
                    }
                }

            }
        }
        return answer;
    }

    public static void main(String[] args) {
        int[] nums={0,0,0};
        List<List<Integer>> answer=threeSum(nums);
        System.out.println(answer);
    }
}
