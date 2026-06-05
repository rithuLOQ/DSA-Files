package StackQueues;

import java.util.Stack;

public class isValidParanthesis {

    public static boolean isValid(String s) {
        // 📦 Create a stack to keep track of the opening brackets
        Stack<Character> stack = new Stack();

        // 🔄 Loop through each character of the string one by one
        for (int i = 0; i < s.length(); i++) {

            // 📥 CASE 1: If it's an opening bracket, push it onto the stack
            if (s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '[') {
                stack.push(s.charAt(i));
            }
            // 📤 CASE 2: If it's a closing bracket, we need to check for a match
            else if (s.charAt(i) == ')' || s.charAt(i) == '}' || s.charAt(i) == ']') {

                // 🔹 Sub-case: Checking for closing parenthesis ')'
                if (s.charAt(i) == ')') {
                    // Safety check: Stack must NOT be empty, and the top item must be '('
                    if (!stack.isEmpty() && stack.peek() == '(') {
                        stack.pop(); // Match found! Remove the opening bracket from the stack
                    }
                    else {
                        return false; // No match found or stack was empty -> Invalid string!
                    }
                }
                // 🔹 Sub-case: Checking for closing curly brace '}'
                else if (s.charAt(i) == '}') {
                    // Safety check: Stack must NOT be empty, and the top item must be '{'
                    if (!stack.isEmpty() && stack.peek() == '{') {
                        stack.pop(); // Match found! Remove the opening bracket from the stack
                    }
                    else {
                        return false; // No match found or stack was empty -> Invalid string!
                    }
                }
                // 🔹 Sub-case: Checking for closing square bracket ']'
                else if (s.charAt(i) == ']') {
                    // Safety check: Stack must NOT be empty, and the top item must be '['
                    if (!stack.isEmpty() && stack.peek() == '[') {
                        stack.pop(); // Match found! Remove the opening bracket from the stack
                    }
                    else {
                        return false; // No match found or stack was empty -> Invalid string!
                    }
                }
            }
        }

        // 🏁 FINAL CHECK: After looking at all characters...
        // If the stack is completely empty, all brackets were closed in the correct order! 🎉
        if (stack.isEmpty()) {
            return true;
        }

        // If there are still brackets left in the stack, it means something wasn't closed (e.g., "((") ❌
        return false;
    }

    public static void main(String[] args) {
        String s = "([)]";
        System.out.println(isValid(s));
    }
}
