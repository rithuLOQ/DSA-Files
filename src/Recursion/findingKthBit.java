package Recursion;
//https://share.gemini.google/FiP64m7Efvd4
//https://leetcode.com/problems/find-kth-bit-in-nth-binary-string/description/
public class findingKthBit {
    public static char findKthBit(int n, int k) {
        return binaryString(n).charAt(k - 1);
    }
    private static String binaryString(int n){
        if (n == 1){
            return "0";
        }
        String bs = binaryString(n-1);
        return bs + "1" + invertAndReverse(bs);
    }
    private static String invertAndReverse(String x){
        StringBuilder flipped = new StringBuilder();
        for (int i = x.length() - 1; i >= 0 ; i--) {
            flipped.append(x.charAt(i) == '0' ? '1' : '0');
        }
        return flipped.toString();
    }
    private static String invert(String x){
        StringBuilder flipped = new StringBuilder();
        for (char bit : x.toCharArray()){
            flipped.append(bit == '0' ? '1':'0');
        }
        return flipped.toString();
    }
    private static String reverse(String x){
        StringBuilder reversed = new StringBuilder();
        for(char bit : x.toCharArray()){
            reversed.append(bit);
        }
        return reversed.reverse().toString();
    }
    //Optimized
    public static char findKthBit1(int n, int k) {
        // Base case: S_1 is always "0" (the only valid index is k = 1)
        if (n == 1) return '0';

        // Total length of S_n follows the pattern: 1, 3, 7, 15... -> (2^n - 1)
        int length = (1 << n) - 1;

        // S_n is structured as: [S_{n-1}] + ["1"] + [reverse(invert(S_{n-1}))]
        // Since both halves have equal length, the inserted "1" sits right in the middle
        int mid = (length / 2) + 1;

        // Case 1: k lands directly on the middle pivot bit
        if (k == mid) {
            return '1';
        }
        // Case 2: k falls in the left half, which is an exact copy of S_{n-1}
        else if (k < mid) {
            return findKthBit1(n - 1, k);
        }
        // Case 3: k falls in the right half (which is S_{n-1} reversed and inverted)
        else {
            // Because the right half is reversed, index 'k' from the left corresponds
            // to index (length - k + 1) in the original S_{n-1}.
            // Example: For length = 7, k = 6 maps to (7 - 6 + 1) = 2nd position.
            int mirroredIndex = length - k + 1;

            // Fetch the original bit from S_{n-1} and flip it to account for inversion
            char mirroredBit = findKthBit1(n - 1, mirroredIndex);
            return mirroredBit == '0' ? '1' : '0';
        }
    }
    public static void main(String[] args) {
        System.out.println(findKthBit(4, 11));
    }
}
