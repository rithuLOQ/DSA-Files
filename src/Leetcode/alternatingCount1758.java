package Leetcode;

public class alternatingCount1758 {
    //https://leetcode.com/problems/minimum-changes-to-make-alternating-binary-string/?envType=daily-question&envId=2026-03-05
    //https://gemini.google.com/share/d8a505e9361e
    public static int minOperations(String s) {
        int countZero=0;
        for (int i=0;i<s.length();i++){
            if (i%2==0){
                if (s.charAt(i)=='1') countZero++;
            }
            else {
                if (s.charAt(i)=='0') countZero++;
            }
        }
        int countOne=s.length()-countZero;
        return Math.min(countOne,countZero);
    }
    public static void main(String[] args) {
        String s="1111";
        System.out.println(minOperations(s));
    }
    public static int chkZerosOnes(String s){
        int countZero=0;
        int countOne=0;
        //This is ignored because the time complexity become O(N^2) as in every iteration the s.substring create a new object
//        while(s.length()>0){
//            if (s.charAt(0)=='0'){
//                countZero++;
//            }
//            else {
//                countOne++;
//            }
//            s=s.substring(1);
//        }
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '0') countZero++;
            else countOne++;
        }
        return Math.abs((countOne-countZero)/2);
    }
}
