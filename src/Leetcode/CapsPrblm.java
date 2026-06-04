package Leetcode;
//https://leetcode.com/problems/detect-capital/description/?envType=problem-list-v2&envId=d515v6rd
public class CapsPrblm {
    public static boolean detectCapitalUse(String word) {
        int count=0;
        for (int i = 0; i < word.length(); i++) {
            if (Character.isUpperCase(word.charAt(i))){
                count++;
            }
        }
        if (count==word.length()||count==0){
            return true;
        }
        return count==1&&Character.isUpperCase(word.charAt(0));
    }

    public static void main(String[] args) {
        System.out.println(detectCapitalUse("g"));
    }
}
