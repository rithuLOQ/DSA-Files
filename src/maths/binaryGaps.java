package maths;
//https://leetcode.com/problems/binary-gap/description/
public class binaryGaps {
    public static int binaryGap(int n) {
        String binary = Integer.toBinaryString(n);
        int max_gap = 0;
        int current_gap = 0;
        boolean first = false;
        int i = 0;
        while (i < binary.length()){
            char temp = binary.charAt(i);
            if (temp == '1'){
                if (first){
                    if (current_gap > max_gap){
                        max_gap = current_gap;
                    }
                }
                current_gap = 1;
                first = true;
            }
            else if (first){
                current_gap++;
            }
            i++;
        }
        return max_gap;
    }

    public static void main(String[] args) {

    }
}
