package maths;
//http://leetcode.com/problems/reach-a-number/submissions/2121400774/
public class ReachingANumber {
    public static int reachNumber(int target) {
        target = Math.abs(target);
        int k = 0;
        int sum = 0;
        while (sum < target){
            k++;
            sum += k;
        }

        while ((sum - target) % 2 != 0){
            k++;
            sum += k;
        }

        return k;
    }

    public static void main(String[] args) {
        System.out.println(reachNumber(3));
    }
}
