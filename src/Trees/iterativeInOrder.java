package Trees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class iterativeInOrder extends Node{
    public iterativeInOrder(int val) {
        super(val);
    }
    public List<Integer> iterativeInOrder(Node node) {
        // List to store the final in-order traversal result (Left -> Root -> Right) 📝
        List<Integer> finalOrder = new ArrayList<>();

        // Stack to remember the parent nodes as we dive deep down into the left subtrees 📚
        Stack<Node> stack = new Stack<>();

        // Infinite loop that we will manually break out of when traversal is complete 🔄
        while (true) {

            // Phase 1: Go as deep left as possible ↙️
            if (node != null) {
                // Push the current node to the stack so we can return to it later 📌
                stack.push(node);
                // Move to the left child
                node = node.left;
            }

            // Phase 2: We hit a null (bottom of the left branch), time to backtrack! ↩️
            else {
                // If the stack is empty, it means we have visited every single node 🏁
                if (stack.isEmpty()) {
                    break;
                }

                // Pop the last visited parent node from the stack 📤
                node = stack.pop();

                // Visit the node (add its value to our result list) 🎯
                finalOrder.add(node.value);

                // Phase 3: Now, shift focus to the right subtree of the popped node ↘️
                node = node.right;
            }
        }

        // Return the completed in-order sorted list 🎁
        return finalOrder;
    }

}
