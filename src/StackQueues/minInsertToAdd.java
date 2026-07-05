package StackQueues;

import java.util.Stack;

public class minInsertToAdd {
    public static int minInsertions(String s) {
        Stack<Character> stack=new Stack<>();
        for (int i=0;i<s.length();i++){
            if (s.charAt(i)==')'){
                if (!stack.isEmpty() && stack.peek()=='(' && i<s.length()-1 && s.charAt(i+1)==s.charAt(i)){
                    stack.pop();
                    i++;
                }
                else {
                    stack.push(s.charAt(i));
                }
            }
            else {
                stack.push(s.charAt(i));
            }
        }
        return stack.size();
    }
    public static void main(String[] args) {
        System.out.println(minInsertions("(()))"));
    }
}
