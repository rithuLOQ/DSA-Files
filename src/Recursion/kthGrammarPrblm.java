package Recursion;
//https://leetcode.com/problems/k-th-symbol-in-grammar/submissions/2212740566/
public class kthGrammarPrblm {
    public static int kthGrammar(int n, int k) {
        return helper(n, new StringBuilder()).charAt(k - 1) - '0';
    }

    private static String helper(int n, StringBuilder str) {
        if (n == 1){
            return "0";
        }
        StringBuilder result = new StringBuilder();
        result.append(helper(n-1, result));
        result.append(invert(result.toString()));
        return result.toString();
    }
    private static String invert(String x){
        StringBuilder flipped = new StringBuilder();
        for (char bit : x.toCharArray()){
            flipped.append(bit == '0' ? '1':'0');
        }
        return flipped.toString();
    }


    //optimized output
    public int kthGrammar1(int n, int k) {
        // Base case: Row 1 always has a single 0
        if (n == 1) {
            return 0;
        }

        // Half the length of the current row (2^(n-2))
        int mid = 1 << (n - 2);

        if (k <= mid) {
            // Left half: exact same value as row (n - 1) at position k
            return kthGrammar1(n - 1, k);
        } else {
            // Right half: flipped value of row (n - 1) at position (k - mid)
            return kthGrammar1(n - 1, k - mid) ^ 1; // XOR 1 flips 0->1 and 1->0
        }
    }
    public static void main(String[] args) {
        System.out.println(kthGrammar(2, 2));
    }
}
