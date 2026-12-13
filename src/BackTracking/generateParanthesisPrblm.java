package BackTracking;

import java.util.ArrayList;
import java.util.List;
//https://leetcode.com/problems/generate-parentheses/submissions/2214743758/?envType=problem-list-v2&envId=backtracking
public class generateParanthesisPrblm {
    public static List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backTrack(result, new StringBuilder(), 0, 0, n);
        return result;
    }

    private static void backTrack(List<String> result, StringBuilder current, int open, int close, int n) {
        if (current.length() == 2 * n){
            result.add(current.toString());
            return;
        }
        if (open < n){
            current.append("(");
            backTrack(result, current, open + 1, close, n);
            current.deleteCharAt(current.length() - 1);
        }
        if (close < open){
            current.append(")");
            backTrack(result, current, open, close + 1, n);
            current.deleteCharAt(current.length() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(generateParenthesis(3));
    }
}
