package Leetcode;
//https://leetcode.com/problems/count-commas-in-range/description/?envType=daily-question&envId=2026-09-08
//https://leetcode.com/problems/count-commas-in-range-ii/submissions/2135789813/?envType=daily-question&envId=2026-09-09
public class countingCommas {
    public int countCommas(int n) {
        int total = 0;
        int threshold = 1000;
        while ( n >= threshold){
            total += n - threshold + 1;
            threshold *= 1000;
        }
        return total;
    }
}
