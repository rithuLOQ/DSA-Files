package StackQueues;

import java.util.Stack;

public class minAddToValid {
    public static int minAddToMakeValid(String s) {
        Stack<Character> stack =new Stack<>();
        for (char i:s.toCharArray()){
            if (i==')'){
                if (!stack.isEmpty()&&stack.peek()=='('){
                    stack.pop();
                }
                else {
                    stack.push(i);
                }
            }
            else {
                stack.push(i);
            }
        }
        return stack.size();
    }

    public static void main(String[] args) {
        System.out.println(minAddToMakeValid("())"));
    }
}
