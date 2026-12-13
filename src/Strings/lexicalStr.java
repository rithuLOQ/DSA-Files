package Strings;

public class lexicalStr {
    public String smallestPalindrome(String s) {
        int[] characters = new int[26];
        for (char ch : s.toCharArray()){
            characters[ch - 'a']++;
        }
        int oddCount = 0;
        char midValue = 0;
        for (int i = 0; i < characters.length; i++) {
            if (characters[i] % 2 != 0){
                oddCount++;
                midValue = (char) (i + 'a');
            }
        }

        StringBuilder left = new StringBuilder();
        for (int i = 0; i < characters.length; i++) {
            int value = characters[i]/2;
            for (int j = 0; j < value; j++) {
                left.append((char) i + 'a');
            }
        }
        return "";
    }
}
