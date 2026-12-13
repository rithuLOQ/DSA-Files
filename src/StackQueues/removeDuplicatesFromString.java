package StackQueues;

import java.util.Stack;
//https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/
public class removeDuplicatesFromString {
    public static String removeDuplicates(String s) {
        if (s == ""){
            return s;
        }
        Stack<Character> stack = new Stack<Character>();
        stack.add(s.charAt(0));
        for (int i = 1; i < s.length(); i++) {
            if (!stack.isEmpty() && stack.peek() == s.charAt(i)){
                stack.pop();
            }
            else {
                stack.push(s.charAt(i));
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        while (!stack.isEmpty()){
            stringBuffer.append(stack.pop());
        }
        stringBuffer.reverse();
        return stringBuffer.toString();
    }

    public static String removeDuplicates1(String s) {
        char[] stack = s.toCharArray();
        int i = 0;

        for (int j = 0; j < s.length(); j++) {
            char ch = stack[j];


            if (i > 0 && stack[i - 1] == ch) {
                i--;
            } else {
                stack[i] = ch;
                i++;
            }
        }
        
        return new String(stack, 0, i);
    }

    public static void main(String[] args) {
        System.out.println(removeDuplicates("azxxzy"));
    }
}
