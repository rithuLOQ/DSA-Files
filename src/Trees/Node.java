package Trees;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Node {
    int value;
    Node right;
    Node left;
    public Node(int val){
        this.value=val;
        this.left=null;
        this.right=null;
    }
    // ====== BINARY TREE TRAVERSAL METHODS ======

    /**
     * 1. PRE-ORDER TRAVERSAL (Root -> Left -> Right)
     * 🚀 Rule: Visit the current node FIRST, then visit the left subtree, then the right subtree.
     */
    void preOrder(Node node) {
        // 🛑 BASE CASE: If the current node is empty (null), turn back!
        if (node == null) {
            return;
        }

        // 👉 STEP 1: Process (print) the current root node
        System.out.print(node.value + " -> ");

        // ↙️ STEP 2: Recursively travel down the entire LEFT subtree
        preOrder(node.left);

        // ↘️ STEP 3: Recursively travel down the entire RIGHT subtree
        preOrder(node.right);
    }

    /**
     * 2. IN-ORDER TRAVERSAL (Left -> Root -> Right)
     * 🚀 Rule: Visit the left subtree FIRST, then the current node, then the right subtree.
     * 💡 Fun Fact: For a Binary Search Tree (BST), this prints values in sorted ascending order!
     */
    void inOrder(Node node) {
        // 🛑 BASE CASE: If the current node is empty (null), turn back!
        if (node == null) {
            return;
        }

        // ↙️ STEP 1: Recursively travel down the entire LEFT subtree
        inOrder(node.left);

        // 👉 STEP 2: Process (print) the current root node
        System.out.print(node.value + " -> ");

        // ↘️ STEP 3: Recursively travel down the entire RIGHT subtree
        inOrder(node.right);
    }

    /**
     * 3. POST-ORDER TRAVERSAL (Left -> Right -> Root)
     * 🚀 Rule: Visit the left subtree FIRST, then the right subtree, and process the current node LAST.
     * 💡 Fun Fact: This is commonly used when you need to delete a tree or calculate its height!
     */
    void postOrder(Node node) {
        // 🛑 BASE CASE: If the current node is empty (null), turn back!
        if (node == null) {
            return;
        }

        // ↙️ STEP 1: Recursively travel down the entire LEFT subtree
        postOrder(node.left);

        // ↘️ STEP 2: Recursively travel down the entire RIGHT subtree
        postOrder(node.right);

        // 👉 STEP 3: Process (print) the current root node
        System.out.print(node.value + " -> ");
    }

    //Level order traversal of binary tree
        public List<List<Integer>> levelOrder(Node rootNode) {
            // This master list will store our final answer floor-by-floor.
            // Example structure: [[1], [2, 3], [4, 5, 6]]
            List<List<Integer>> finalMultiLevelList = new ArrayList<>();

            // 🛑 Edge Case: If the tree is completely empty, there's nothing to traverse!
            // We return our empty master list right away.
            if (rootNode == null) {
                return finalMultiLevelList;
            }

            // This Queue acts as our waiting line (FIFO - First In, First Out).
            // It keeps track of which nodes we need to visit next.
            Queue<Node> waitingQueue = new LinkedList<>();

            // Step 1: Kickstart the process by pushing the top-most root node (Floor 0) into the line.
            waitingQueue.add(rootNode);

            // Step 2: Keep processing as long as there are nodes waiting in our line.
            while (!waitingQueue.isEmpty()) {

                // 🎯 CRITICAL STEP: At this exact moment, the number of elements in the queue
                // represents EXACTLY how many nodes live on this current floor/level.
                // We must lock this number down because the queue size will change dynamically inside the loop.
                int nodesOnCurrentFloor = waitingQueue.size();

                // This temporary list will store the numbers found ONLY on this specific floor.
                List<Integer> singleFloorList = new ArrayList<>();

                // Step 3: Run a strict loop to process ONLY the nodes belonging to this floor.
                for (int i = 0; i < nodesOnCurrentFloor; i++) {

                    // Pull out the node at the very front of the waiting line.
                    Node activeNode = waitingQueue.poll();

                    // Grab its data value and add it to our current floor's checklist.
                    singleFloorList.add(activeNode.value);

                    // Look downstairs to the next floor:
                    // If a left child exists, make it join the back of the waiting line.
                    if (activeNode.left != null) {
                        waitingQueue.add(activeNode.left);
                    }

                    // If a right child exists, make it join the back of the waiting line right after the left child.
                    if (activeNode.right != null) {
                        waitingQueue.add(activeNode.right);
                    }
                }

                // Step 4: Now that the for-loop has finished, we have completely cleared this floor!
                // We pack up this floor's list and add it as a single entry into our master list.
                finalMultiLevelList.add(singleFloorList);
            }

            // Step 5: The queue is empty, meaning all floors have been fully explored. Return the final result!
            return finalMultiLevelList;
        }
}

