package Trees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class iterativePreOrder extends Node{

    public iterativePreOrder(int val) {
        super(val);
    }
    public List<Integer> iterativePreOrder(Node root) {
        // List to store the final pre-order traversal result (Root -> Left -> Right) 📝
        List<Integer> finalOrder = new ArrayList<>();

        // Base case: If the tree is empty, return the empty list 🛑
        if (root == null) {
            return finalOrder;
        }

        // Stack to keep track of the nodes during the iterative traversal 📚
        Stack<Node> stack = new Stack<>();

        // Start by pushing the root node onto the stack 🏁
        stack.push(root);

        // Process nodes until there are no more nodes left in the stack 🔄
        while (!stack.isEmpty()) {
            // Pop the top node from the stack to visit it 📤
            Node current = stack.pop();

            // Visit the current node by adding its value to the result list 🎯
            finalOrder.add(current.value);

            /* * CRITICAL STEP FOR STACK (LIFO):
             * We push the RIGHT child first, so it sits at the bottom of the stack.
             * This ensures the LEFT child stays on top and gets processed first in the next iteration! 🧭
             */
            if (current.right != null) {
                stack.push(current.right);
            }

            // Push the LEFT child next so it is on the very top of the stack ⚡
            if (current.left != null) {
                stack.push(current.left);
            }
        }

        // Return the completed pre-order traversal list 🎁
        return finalOrder;
    }
}
