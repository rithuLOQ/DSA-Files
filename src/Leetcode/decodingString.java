package Leetcode;
//https://leetcode.com/problems/decode-string/description/
public class decodingString {
    public String decodeString(String s){
        int[] index = new int[]{0};
        return helper(s, index);
    }

    private String helper(String s, int[] index) {
        StringBuilder res = new StringBuilder();
        int k = 0;
        while (index[0] < s.length()){
            char ch = s.charAt(index[0]);
            if (Character.isDigit(ch)){
                k = k * 10 + (ch - '0');
            }
            else if (ch == '[') {
                index[0]++;
                String nestedStr = helper(s, index);
                while (k > 0){
                    res.append(nestedStr);
                    k--;
                }
            }
            else if (ch == ']'){
                return res.toString();
            }
            else {
                res.append(ch);
            }
            index[0]++;
        }
        return res.toString();
    }

}
