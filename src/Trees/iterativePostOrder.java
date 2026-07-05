package Trees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class iterativePostOrder extends Node{
    public iterativePostOrder(int val) {
        super(val);
    }
    public List<Integer> iterativePostOrder(Node root) {
        // List to store the final post-order traversal result (Left -> Right -> Root) 📝
        List<Integer> finalOrder = new ArrayList<>();

        // Base case: If the tree is empty, return the empty list 🛑
        if (root == null) {
            return finalOrder;
        }

        // Stack 1 is used to traverse the tree and control the order of processing 🗂️
        Stack<Node> stack1 = new Stack<>();
        // Stack 2 acts as a temporary reverse buffer to get the final Post-Order sequence 🔄
        Stack<Node> stack2 = new Stack<>();

        // Start by pushing the root node onto the first stack 🏁
        stack1.push(root);

        // First Loop: Process all nodes using Stack 1 and push them to Stack 2 🔄
        while (!stack1.isEmpty()) {
            // Pop the top node from Stack 1 📤
            Node node = stack1.pop();

            // Push it straight into Stack 2.
            // This reverses the order so that the root ends up at the very bottom of Stack 2! 📥
            stack2.push(node);

            /* * CRITICAL ORDER FOR POST-ORDER:
             * We push LEFT first, then RIGHT into Stack 1.
             * When popped out of Stack 1, the RIGHT child comes out first and goes into Stack 2.
             * This sets up Stack 2 to be ordered as: Root -> Right -> Left (from bottom to top).
             */
            if (node.left != null) {
                stack1.push(node.left);
            }
            if (node.right != null) {
                stack1.push(node.right);
            }
        }

        // Second Loop: Empty Stack 2 into our final list 🎈
        // Since Stack 2 is LIFO, popping (Root -> Right -> Left) reverses it perfectly into (Left -> Right -> Root)!
        while (!stack2.isEmpty()) {
            finalOrder.add(stack2.pop().value);
        }

        // Return the completed post-order traversal list 🎁
        return finalOrder;
    }
}
