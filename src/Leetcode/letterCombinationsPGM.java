package Leetcode;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

//https://leetcode.com/problems/letter-combinations-of-a-phone-number/description/
public class letterCombinationsPGM {
    //Before understanding please view the question once
    public static void combs(String processed,String unprocessed){
        //This enters when the program attains its last recursive call were the unprocessed is empty
        if (unprocessed.isEmpty()){
            System.out.print(processed + " ");
            return;
        }
        //see the page 65 for more detail
        int digit=unprocessed.charAt(0) - '0';// Converts the '2' into 2
        for (int i=(digit-1)*3;i<digit*3;i++){
            //ch is the 1st character of the element in each i mentioned in note
            char ch=(char) ('a'+i);// here we are doing "a" + i is to access every element from a mentioned in pg 65
            combs(processed+ch, unprocessed.substring(1));
        }
    }
    //Return in arrayList
    public static ArrayList<String> combsArray(String processed, String unprocessed){
        if (unprocessed.isEmpty()){
            ArrayList<String> arr=new ArrayList<>();
            arr.add(processed);
            return arr;
        }
        ArrayList<String> arr1=new ArrayList<>();
        int digit=unprocessed.charAt(0) - '0';// Converts the '2' into 2
        for (int i=(digit-1)*3;i<digit*3;i++){
            char ch=(char) ('a'+i);// here we are doing "a" + i is to access every element from a mentioned in pg 66
            arr1.addAll(combsArray(processed+ch, unprocessed.substring(1)));
        }
        return arr1;
    }















//https://leetcode.com/problems/letter-combinations-of-a-phone-number/description/

    // 📱 KEYPAD DICTIONARY
    // We use a static array to map a digit to its corresponding letters.
    // The index of the array perfectly matches the phone dial pad.
    // For example, KEYPAD[2] returns "abc", and KEYPAD[7] returns "pqrs".
    private static final String[] KEYPAD = {
            "",     // Index 0: Not used in this problem, but keeps the index matching the digit
            "",     // Index 1: Not used
            "abc",  // Index 2
            "def",  // Index 3
            "ghi",  // Index 4
            "jkl",  // Index 5
            "mno",  // Index 6
            "pqrs", // Index 7
            "tuv",  // Index 8
            "wxyz"  // Index 9
    };

    // 🚦 MAIN METHOD
    // This is the method LeetCode calls. It sets everything up.
    public static List<String> letterCombinations(String digits) {
        // Create an empty list to hold all our final combinations
        List<String> result = new ArrayList<>();

        // 🛑 EDGE CASE CHECK
        // If the user types nothing (e.g., ""), we should return an empty list immediately.
        // Without this, our recursive function would try to process an empty string and add "" to the result.
        if (digits.isEmpty()) {
            return result;
        }

        // 🚀 START THE RECURSION
        // processed: starts as "" (we haven't built any combinations yet)
        // unprocessed: starts as the full input (e.g., "23")
        // result: we pass our empty list so the helper can add finished words to it
        combHelper("", digits, result);

        // Once the recursion finishes exploring all branches, we return the fully populated list! 🎉
        return result;
    }

    // 🔄 RECURSIVE HELPER METHOD
    // This function calls itself over and over to build the combinations one letter at a time.
    private static void combHelper(String processed, String unprocessed, List<String> result) {

        // 🎯 BASE CASE (When do we stop?)
        // If 'unprocessed' is empty, it means we have looked at every digit.
        // Therefore, 'processed' now holds a complete combination!
        if (unprocessed.isEmpty()) {
            result.add(processed); // 💾 Save the finished combination to our list
            return; // 🔙 Go back up the recursion tree to find the next combination
        }

        // 🔢 EXTRACT THE CURRENT DIGIT
        // Look at the very first character of the remaining digits.
        // Example: If unprocessed is "23", charAt(0) is '2'.
        // We subtract '0' (ASCII value 48) to convert the character '2' into the actual integer 2.
        int digit = unprocessed.charAt(0) - '0';

        // 📖 LOOKUP THE LETTERS
        // Go to our KEYPAD array and grab the letters for that digit.
        // If digit is 2, letters becomes "abc".
        String letters = KEYPAD[digit];

        // 🔁 EXPLORE ALL OPTIONS (The "Backtracking" part)
        // Loop through every single letter belonging to the current digit.
        for (int i = 0; i < letters.length(); i++) {

            // Grab one letter at a time (e.g., 'a', then 'b', then 'c')
            char ch = letters.charAt(i);

            // 📞 RECURSIVE CALL
            // 1. Add our newly picked character 'ch' to the 'processed' string.
            // 2. Remove the first digit from 'unprocessed' using substring(1) because we just handled it.
            // Example: If processed was "", and unprocessed was "23".
            // We pass processed="a" and unprocessed="3" into the next level.
            combHelper(processed + ch, unprocessed.substring(1), result);
        }
    }


    public static void main(String[] args) {
        List<String> arr= letterCombinations("32");
        System.out.println(arr);
    }
}
