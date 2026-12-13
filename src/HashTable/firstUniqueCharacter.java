package HashTable;

import java.util.HashMap;

public class firstUniqueCharacter {
    //This is using hashmaps which produce more time than the second function
    public static int firstUniqChar(String s) {
        HashMap<Character, Integer> dataset = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            if (dataset.get(s.charAt(i)) == null){
                dataset.put(s.charAt(i), 1);
            }
            else {
                int val = dataset.get(s.charAt(i)) + 1;
                dataset.put(s.charAt(i), val);
            }

        }
        int i = 0;
        while (i < s.length()){
            if (dataset.get(s.charAt(i)) == 1){
                return i;
            }
            i++;
        }
        return -1;
    }

    //This is using a simple array
    public static int firstUniqueChar2(String s){
        // Were gonna count the number time a character occurred using array
        //when we do character - a. then we will receive an index from [0-26].
        // then we'll increase that index element by 1 each tym we see the element.
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char temp = s.charAt(i);
            count[temp -'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            //if any number has 1 then it is the first non-repeating character in string s.
            if (count[s.charAt(i) - 'a'] == 1){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(firstUniqChar("aabb"));
    }
}
