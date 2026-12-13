package Leetcode;

public class removeTheParanthesis {
    public String removeOuterParentheses(String s) {
        //Creating new result string to append the brackets ()
        StringBuilder str = new StringBuilder();
        //Depth is the number that mentions in which level of bracket we are
        int depth = 0;
        for(char ch : s.toCharArray()){
            if (ch == '('){
                // If the Depth is 0 then it says the bracket is outer most so it wont add it
                if (depth > 0){
                    str.append(ch);
                }
                depth++;
            }
            else {
                depth--;
                if (depth > 0){
                    str.append(ch);
                }
            }
        }
        return str.toString();
    }
}
