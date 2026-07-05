package Arrays;
import Heaps.Main;

import java.util.Arrays;
public class leftAndRightSum {
    public static int[] leftRightDifference(int[] nums) {
        int[] leftSum=new int[nums.length];
        int[] rightSum=new int[nums.length];

        int count=0;
        for (int i = 0; i < nums.length; i++) {
            leftSum[i]=count;
            count+=nums[i];
        }
        count=0;
        for (int i = nums.length-1; i >=0; i--) {
            rightSum[i]=count;
            count+=nums[i];
        }

        int[] answer=new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            answer[i]= Math.abs(leftSum[i]-rightSum[i]);
        }
        return answer;

    }

    public static void main(String[] args) {
        int[] arr={1};
        System.out.println(Arrays.toString(leftRightDifference(arr)));
    }
}
