package Arrays;
//https://leetcode.com/problems/count-elements-with-maximum-frequency/description/
public class maxSumFreq {
    public int maxFrequencyElements(int[] nums) {
        int[] freq = new int[101];
        int maxFreq = 0;
        int total = 0;
        for (int num : nums){
            freq[num]++;
            int currentFreq = freq[num];
            if (currentFreq > maxFreq){
                maxFreq = currentFreq;
                total = currentFreq;
            }
            else if(maxFreq == currentFreq){
                total += maxFreq;
            }
        }
        return total;
    }
}
