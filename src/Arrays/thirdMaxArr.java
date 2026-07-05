package Arrays;
import java.util.Arrays;
public class thirdMaxArr {
    public static int thirdMax(int[] nums) {
        if(nums.length<=2){
            return nums[nums.length-1];
        }
        int[] uniqueNumbers = Arrays.stream(nums).distinct().toArray();
        Arrays.sort(uniqueNumbers);
        return nums[uniqueNumbers.length-3];
    }

    public static void main(String[] args) {
        int ans=thirdMax(new int[] {3,2,1});
        System.out.println(ans);
    }
}
