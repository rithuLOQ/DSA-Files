package BackTracking;

public class climbingStairs {
    public static int climbStairs(int n) {
        int[] memo = new int[n + 1];
        return helper(n, memo);
    }

    private static int helper(int n, int[] memo) {
        if (n == 0) return 1;
        if (n < 0) return 0;
//It will keep on storing the number of combination of paths we can achieve in the N number.
// So that if in the future we got to do the same operation in the different Area of the recursion
// then we can use the Value that is stored in the array
        if (memo[n] != 0) {
            return memo[n];
        }

        memo[n] = helper(n - 1, memo) + helper(n - 2, memo);
        return memo[n];
    }

    public static void main(String[] args) {
        System.out.println(climbStairs(4));
    }
}
