package Leetcode;
//https://leetcode.com/problems/maximum-product-of-two-digits/description/?envType=daily-question&envId=2026-07-25
public class maxProductPrblm {
    public static int maxProduct(int n) {
        int max1 = 0;
        int max2 = 0;
        while (n > 0){
            int temp = n % 10;
            if (max1 < temp){
                max2 = max1;
                max1 = temp;
            }
            else if (max2 < temp){
                max2 = temp;
            }

            n = n / 10;
        }
        return max1 * max2;
    }

    //https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/description/?envType=daily-question&envId=2026-07-27
    public static int maxProduct(int[] nums) {
        int max1 = 0;
        int max2 = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max1){
                max2 = max1;
                max1 = nums[i];
            } else if (nums[i] > max2) {
                max2 = nums[i];
            }
        }
        return (max1-1)*(max2-1);
    }
    public static void main(String[] args) {
        System.out.println(maxProduct(267));
        int[] arr = {3,7};
        System.out.println(maxProduct(arr));
    }
}
