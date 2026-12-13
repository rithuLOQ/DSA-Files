package Strings;

public class KarpRabin {
    private final static int PRIME = 101;

    private static double calculateHash(String str){
        double hash = 0;
        for (int i = 0; i < str.length(); i++) {
            hash = hash + str.charAt(i) * Math.pow(PRIME, i);
        }
        return hash;
    }

    private static double updateHash(double prev, char oldChar, char newChar, int patternLength){
        double newHash = (prev - oldChar) / PRIME;
        newHash = newHash + newChar * Math.pow(PRIME, patternLength - 1);
        return newHash;
    }

    public static double search(String text, String pattern){
        double patternHash = calculateHash(pattern);
        double textHash = calculateHash(text.substring(0, pattern.length()));
        for (int i = 0 ; i <= text.length() - pattern.length() ; i++){
            if (textHash == patternHash){
                if (text.substring(i, i + pattern.length()).equals(pattern)){
                    return i;
                }
            }
            if (i < text.length() - pattern.length()){
                textHash = updateHash(textHash, text.charAt(i), text.charAt(i + pattern.length()), pattern.length());
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(search("Rithul Sanjana", "Sanjana"));
    }
}
