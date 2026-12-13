package Arrays;
import java.util.Arrays;
import java.util.logging.Logger;

public class thirdMaxArr {

    //More time complexity
    public static int thirdMax(int[] nums) {
        int[] uniqueNums = Arrays.stream(nums).distinct().sorted().toArray();
        if (uniqueNums.length >= 3){
            return uniqueNums[uniqueNums.length-3];
        }
        return uniqueNums[uniqueNums.length-1];
    }

    //optimal solution
    public static int thirdMax1(int[] nums){
        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;
        for (int num : nums){
            if (num == first || num == second || num==third){
                continue;
            }
            if (num > first){
                third = second;
                second = first;
                first = num;
            }
            else if (num > second){
                third = second;
                second = num;
            }
            else if (num > third){
                third = num;
            }
        }
        if (third == Long.MIN_VALUE){
            return (int) first;
        }
        return (int) third;
    }

    public static void main(String[] args) {
        int ans=thirdMax1(new int[] {1, 2});
        System.out.println(ans);
    }
}
