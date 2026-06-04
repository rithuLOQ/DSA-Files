package Leetcode;

import java.util.ArrayList;
import java.util.List;

public class findingWordsContain {
    public static List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> indexes=new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            if (contains(words[i],x)){
                indexes.add(i);
            }
        }
        return indexes;
    }

    private static boolean contains(String word, char x) {
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i)==x){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String[] words={"leet","code"};
        System.out.println(findWordsContaining(words,'e'));
    }
}
