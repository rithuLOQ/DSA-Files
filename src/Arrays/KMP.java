package Arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class KMP {
    private static int[] LPS(String pattern){
        int[] lps=new int[pattern.length()];
        int len=0;
        lps[0]=0;
        int i=1;
        while (i<pattern.length())
            if (pattern.charAt(len)==pattern.charAt(i)){
                len++;
                lps[i]=len;
                i++;
            }
            else {
                 if (len==0){
                     lps[i]=0;
                     i++;
                 }
                 else {
                     len=lps[len-1];
                 }
            }
        return lps;
    }

    public static String firstOccuranceKMP(String text, String Pattern){
        int[] lps=LPS(Pattern);
        ArrayList<Integer> result=new ArrayList<>();
        int i=0;
        int j=0;
        while (i<text.length()){
            if (text.charAt(i)==Pattern.charAt(j)){
                i++;
                j++;
            }
            if (j == Pattern.length()){
                result.add(i-j);
                j = lps[j - 1];
            }
            else if (i < text.length() && text.charAt(i) != Pattern.charAt(j)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(firstOccuranceKMP("aabaacaadaabaaba", "aaba"));
    }
}
