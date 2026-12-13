package Leetcode;
//https://leetcode.com/problems/shuffle-string/submissions/2144206982/
public class shuffleString {
    public static String restoreString(String s, int[] indices) {
        char[] result = new char[s.length()];
        for (int i = 0; i < indices.length; i++) {
            result[indices[i]] = s.charAt(i);
        }
        return new String(result);
    }

    public static void main(String[] args) {
        int[] arr = {4,5,6,7,0,2,1,3};
        System.out.println(restoreString("codeleet", arr));
    }
}
