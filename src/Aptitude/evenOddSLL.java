package Aptitude;

import java.util.ArrayList;

/**
 * APTITUDE PROBLEM: Segregate Even and Odd Nodes in a Singly Linked List
 * ----------------------------------------------------------------------
 * Goal: Rearrange the linked list so all even numbers appear before all odd
 *       numbers, while preserving their original relative order (Stability).
 *
 * Time Complexity : O(N) - We traverse the original list exactly once.
 * Space Complexity: O(N) - Currently creates new nodes for the partitioned lists.
 *                   (Note: Can be optimized to O(1) space by re-linking existing nodes).
 */
public class evenOddSLL {

    // Global pointers to track the start, end, and length of the main list
    Node head = null;
    Node tail = null;
    int size = 0;

    /**
     * Inserts a new node at the end of the linked list in O(1) time
     * using the 'tail' pointer.
     */
    void insert(int val) {
        Node newNode = new Node(val);

        if (head == null) {
            // List is currently empty; new node becomes both head and tail
            head = newNode;
            tail = head;
        } else {
            // Attach new node to the end and advance the tail pointer
            tail.next = newNode;
            tail = tail.next;
        }
        size++;
    }

    /**
     * Splits the list into two separate sub-lists (Even and Odd) and merges them.
     */
    void splitEvenOdd(Node head) {
        Node current = head;

        // Head and tail pointers for the two separate buckets
        Node evenHead = null, evenTail = null;
        Node oddHead = null, oddTail = null;

        // Step 1: Traverse the entire original list
        while (current != null) {

            // Check if the current node's value is EVEN
            if (current.value % 2 == 0) {
                if (evenHead == null) {
                    evenHead = new Node(current.value); // Initialize even list
                    evenTail = evenHead;
                } else {
                    evenTail.next = new Node(current.value); // Append to even list
                    evenTail = evenTail.next;
                }
            }
            // Otherwise, the value is ODD
            else {
                if (oddHead == null) {
                    oddHead = new Node(current.value); // Initialize odd list
                    oddTail = oddHead;
                } else {
                    oddTail.next = new Node(current.value); // Append to odd list
                    oddTail = oddTail.next;
                }
            }

            // Move to the next node in the original list
            current = current.next;
        }

        // Step 2: Merge the Even list and Odd list
        // ⚠️ EXAM EDGE CASE WARNING: If the input list has NO even numbers,
        // 'evenTail' will be null and 'evenTail.next' will throw a NullPointerException!
        if (evenHead == null) {
            print(oddHead); // All numbers were odd
        } else {
            evenTail.next = oddHead; // Link the end of even list to the start of odd list
            print(evenHead);         // Even list head is now the overall new head
        }
    }

    /**
     * Helper method to traverse the list and print elements cleanly as an ArrayList.
     */
    private void print(Node head) {
        ArrayList<Integer> list = new ArrayList<>();
        Node pointer = head;

        while (pointer != null) {
            list.add(pointer.value);
            pointer = pointer.next;
        }
        System.out.println(list);
    }

    public static void main(String[] args) {
        evenOddSLL evenOdd = new evenOddSLL();

        // Sample Input: 24 -> 83 -> 88 -> 98 -> 101
        evenOdd.insert(24);
        evenOdd.insert(83);
        evenOdd.insert(88);
        evenOdd.insert(98);
        evenOdd.insert(101);

        // Expected Output: [24, 88, 98, 83, 101]
        evenOdd.splitEvenOdd(evenOdd.head);
    }

    /**
     * Standard Node blueprint for a Singly Linked List.
     */
    private class Node {
        int value;
        Node next; // Reference to the next node in memory

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }
}