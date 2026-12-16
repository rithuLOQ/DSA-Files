package LinkedList.SinglyLL;

import LinkedList.Questions.InterviewQns;

public class LL {
    private Node head;
    private Node tail;
    private int size=0;
    public LL(){
        this.size=0;
    }

    public Node returninghead(){
        return head;
    }
    public void display(){
        System.out.print("All Values: ");
        Node temp=head;
        while (temp!=null){
            System.out.print(temp.value+" -> ");
            temp=temp.next;
        }
        System.out.println("END");
    }
    public void insertFirst(int val){
        //Here the node is added at first (ie) from LHS
        //So the tail remains the same as it is defined once but the head moves left as each node gets added
        Node node=new Node(val);
        node.next=head;
        head=node;
        if (tail==null){
            tail=head;
        }
        size++;
    }
    public void insertLast(int val){
        //Here the node is added at last (ie) from RHS
        //So the head remains the same as it is defined once but the tail moves right as each node gets added
        if (tail == null) {
            insertFirst(val);
            return;
        }
        Node node = new Node(val);
        tail.next = node;
        tail = node;
        size++;
    }
    public void insertIndex(int val,int index){
        //If there is no head
        if (head==null){
            insertFirst(val);
        }
        //If there is no tail
        if (tail==null){
            insertLast(val);
        }
        //Move the pointer to particular index's previous index. At the end of the loop the temp points to a node
        //which is predecessor for target index node
        //So the predecessor's previous next is equal to newly added node's next and predecessor's new next is equal to newly added node
        Node temp=head;
        for (int i=1;i<index;i++){
            temp=temp.next;
        }
        Node node=new Node(val,temp.next);
        temp.next=node;
        size++;
    }

    //Inserting using recursion My method but won't word head
    public void insertIndexRecursion(int val,int index){
        insertIndexRecursionPart(head,val,index);
    }
    private void insertIndexRecursionPart(Node indexing,int val,int index){
        if (index==0){
            Node node=new Node(val);
            node.next=indexing.next;
            indexing.next=node;
            return;
        }
        insertIndexRecursionPart(indexing.next,val,index-1);
    }

    // insert using recursion Kunal method
    // 📌 Public wrapper method that the user calls to insert a value at a specific index
    public void insertRec(int val, int index) {
        // 💡 We start the recursion from the 'head' node.
        // Since the head node itself might change (e.g., if we insert at index 0),
        // we update 'head' with the node returned by the helper method.
        head = insertRec(val, index, head);
    }

    // 🔄 Private helper method that performs the actual recursive insertion
    private Node insertRec(int val, int index, Node node) {

        // 🎯 BASE CASE: We have reached the desired index where the new node should be placed.
        if (index == 0) {
            // 🧱 Create a new node with the given value.
            // The new node's 'next' reference points to the current 'node' at this position.
            Node temp = new Node(val, node);

            // 📈 Increment the total size of the linked list
            size++;

            // 🔄 Return this newly created node so the previous recursive call can link to it.
            return temp;
        }

        // 🚶‍♂️ RECURSIVE STEP: Move deeper into the list to find the correct insertion index.
        // 1. 'index--' passes the current index to the next call, and then decrements it for subsequent steps.
        // 2. We pass 'node.next' to move to the next node in the list.
        // 3. The recursive call returns the updated structure of the rest of the list,
        //    which we re-link back to 'node.next'.
        node.next = insertRec(val, index-1, node.next);

        // 🔁 Return the current node up the call stack to maintain the rest of the list connections intact.
        return node;
    }
    public void deleteFirst(){
        System.out.println("Deleted item: "+ head.value);
        head=head.next;
        if (head==null){
            tail=null;
        }
        size--;
        display();
    }
    public void deleteLast(){
        //To delete the last node. we should have access to last-1 node.
        //So if we iterate from 1 to size-1. that gives us the last-1 element.
        //Then making that node as tail and tail.next points to null not the deleted node
        System.out.println("Deleted item: " + tail.value);
        Node temp=head;
        for (int i=1;i<size-1;i++){
            temp=temp.next;
        }
        tail=temp;
        tail.next=null;
        size--;
        display();
    }
    //Another type for deleting the last element
    public void deleteLast2(){
        Node secondLast=get(size-1);
        int val=tail.value;
        tail=secondLast;
        tail.next=null;
        size--;
        System.out.println("Deleted item Type 2: " + val);
        display();
    }
    public void deleteIndex(int index){
        //get function of index-1 gives the previous node of the target deletion node
        Node prev=get(index-1);
        int val=prev.next.value;
        prev.next=prev.next.next;
        System.out.println("Deleted Value: " + val);
        display();
    }
    //Returns the value of the given index. 1-Based
    public int getValue(int index) {
        Node temp=head;
        for (int i=1;i<index;i++){
            temp=temp.next;
        }
        return temp.value;
    }

    //Returns the reference for the given index
    public Node get(int index) {
        Node temp=head;
        for (int i=1;i<index;i++){
            temp=temp.next;
        }
        return temp;
    }
    public int find(int val){
        Node temp=head;
        int n=0;
        while (temp!=null){
            n++;
            if (temp.value == val) {
               return n;
            }
            temp=temp.next;
        }
        return -1;
    }

    //https://leetcode.com/problems/remove-duplicates-from-sorted-list/description/?envType=problem-list-v2&envId=linked-list
    public void duplicate(){
        Node node=head;
        while (node.next!=null){
            if (node.next.value==node.value){
                node.next=node.next.next;
            }
            else {
                node=node.next;
            }
        }
        tail=node;
        tail.next=null;
    }
    //https://leetcode.com/problems/merge-two-sorted-lists/submissions/2007304585/
    //This is method that leetcode accepts
    /*
    // 🧱 Definition for singly-linked list node.
class ListNode {
    int val;
    ListNode next;

    // Constructors
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // 🏁 Create a dummy node to act as the anchor for the new merged list.
        // This avoids handling edge cases for the head of the list separately.
        ListNode dummyHead = new ListNode();

        // 🧭 'tail' will keep track of the last node in our newly merged list.
        ListNode tail = dummyHead;

        // 🔄 Loop runs as long as BOTH lists have elements left to compare
        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                // 🔗 Connect tail to the smaller node (from list1)
                tail.next = list1;
                // 🚶‍♂️ Move list1 pointer forward
                list1 = list1.next;
            } else {
                // 🔗 Connect tail to the smaller node (from list2)
                tail.next = list2;
                // 🚶‍♂️ Move list2 pointer forward
                list2 = list2.next;
            }
            // 🔄 Move the tail pointer forward to the newly added node
            tail = tail.next;
        }

        // 📑 After the loop, one of the lists might still have remaining nodes.
        // We append all remaining nodes of that list directly to the tail.
        tail.next = (list1 != null) ? list1 : list2;

        // 🎁 Return the actual starting node of the merged list, skipping the dummy head.
        return dummyHead.next;
    }
}
     */

    //This returns linkedList itself similar to leetcode method but light tweaks
    public static LL merge(LL first, LL second) {
        // 🧭 Initialize pointers to the head nodes of both sorted input lists
        Node f = first.head;
        Node s = second.head;

        // 🏗️ Create a brand new linked list instance to store our merged, sorted result
        LL ans = new LL();

        // 🔄 PHASE 1: Compare and Merge
        // This loop runs as long as BOTH lists still have elements left to compare.
        while (f != null && s != null) {
            if (f.value < s.value) {
                // 📥 If the current value in the first list is smaller, add it to the result list
                ans.insertLast(f.value);
                // 🚶‍♂️ Advance the pointer in the first list
                f = f.next;
            } else {
                // 📥 If the current value in the second list is smaller (or equal), add it to the result list
                ans.insertLast(s.value);
                // 🚶‍♂️ Advance the pointer in the second list
                s = s.next;
            }
        }

        // 📑 PHASE 2: Cleanup Remaining Elements
        // After the main loop, one list will be completely exhausted, but the other might still have elements.

        // 🔍 If the first list still has remaining elements, append them all to the end of the result list
        while (f != null) {
            ans.insertLast(f.value);
            f = f.next;
        }

        // 🔍 If the second list still has remaining elements, append them all to the end of the result list
        while (s != null) {
            ans.insertLast(s.value);
            s = s.next;
        }

        // 🎁 Return the newly constructed, fully merged and sorted linked list
        return ans;
    }

    //To understand this bubble sort. check the bubble sort code in recursion folder
    //and https://youtu.be/70tx7KcMROc?t=5469&si=5BdmzlpYbPVCvjgk this part of video
    //or the LinkedListQuestions pdf
    public void bubbleSort(int row,int col){
        if (row==0){
            return;
        }
        if (row>col){
            Node first=get(col);
            Node second=get(col+1);
            if (first.value > second.value) {
                // swap
                if (first == head) {
                    head = second;
                    first.next = second.next;
                    second.next = first;
                } else if (second == tail) {
                    Node prev = get(col - 1);
                    prev.next = second;
                    tail = first;
                    first.next = null;
                    second.next = tail;
                } else {
                    Node prev = get(col - 1);
                    prev.next = second;
                    first.next = second.next;
                    second.next = first;
                }
            }
            bubbleSort(row, col + 1);
        } else {
            bubbleSort(row - 1, 0);
        }
    }
    //Reversing type 1 with recursion concept, where the pointer moves till the
    //End at first itself and then makes the last point as head. then again
    //When the recursion(backward pass) happens, the tail gets updated as we can see
    //in each recursion the node itself becomes tail and goes upper recursion part
    //https://youtu.be/70tx7KcMROc?t=6446&si=PjZPHaex6dfGpowG check this for more understanding
    public void reverse(Node node){
        if (node.next==null){
            head=node;
            head.next=node.next;
            return;
        }
        reverse(node.next);
        tail.next=node;
        tail=node;
        tail.next=null;
    }

    //reverse in iterative format. with three pointer
    // google, microsoft, apple, amazon: https://leetcode.com/problems/reverse-linked-list/
    //In leetcode i did in different way but is correct
    public Node reverseType2(Node node){
        //Prev is previous node of the node
        Node prev=null;
        //Present Node
        Node present=node;
        //After is the node which is next node of present
        Node after=present.next;
        while (present!=null){
            //Here the reversing part starts
            present.next=prev;
            prev=present;
            present=after;
            if (after!=null) after=after.next;
        }
        //the present becomes null so the previous of present is last node
        //last node becomes head while reversing. so head=prev.
        head=prev;
        return head;
    }

    //https://youtu.be/70tx7KcMROc?t=7536&si=DF-SKZGaP73l0d43
    // Google, Microsoft, Facebook: https://leetcode.com/problems/reverse-linked-list-ii/
    public Node reverseBetween(Node head,int left,int right){
        if (left == right) {
            return head;
        }
        Node current=head;
        Node prev=null;
        // skip the first left-1 nodes
        for (int i=0;i < left - 1 && current != null ;i++){
            prev=current;
            current=current.next;
        }
        Node newEnd=current;
        Node last=prev;
        Node after=current.next;
        // reverse between left and right
        for (int i = 0; i < right-left+1 && current!=null; i++) {
            current.next=prev;
            prev=current;
            current=after;
            if (after.next!=null){
                after=after.next;
            }
        }
        if (last!=null){
            last.next=prev;
        }
        else {
            head=prev;
        }
        newEnd.next=current;
        return head;
    }
    public Node middleNode(Node head) {
        // Edge case check: If the list is empty or has only one node,
        // that node is automatically the middle.
        if (head == null || head.next == null) {
            return head;
        }

        // Initialize both pointers at the start (head) of the linked list.
        Node s = head; // Slow pointer (Tortoise) -> Moves 1 node per iteration
        Node f = head; // Fast pointer (Hare)    -> Moves 2 nodes per iteration

        // The loop continues as long as the fast pointer hasn't reached the end.
        // 'f != null' ensures we don't cause a NullPointerException for odd-length lists.
        // 'f.next != null' ensures we don't crash when trying to jump two steps forward.
        while (f != null && f.next != null) {
            s = s.next;         // Move slow pointer forward by 1 step
            f = f.next.next;    // Move fast pointer forward by 2 steps
        }

        // Key Intuition: Because 'f' travels exactly twice as fast as 's',
        // by the exact moment 'f' reaches the end of the list,
        // 's' will be perfectly positioned right at the middle node! 🎯
        return s;
    }
    //    https://leetcode.com/problems/palindrome-linked-list/
    public boolean palindrome(Node head) {
        // Step 1: Find the middle node of the linked list 📍
        Node mid = middleNode(head);

        // Step 2: Reverse the second half of the list starting from the middle node 🔄
        Node headSecond = reverseType2(mid);

        // Keep a reference to the reversed second half's head so we can restore the list later 💾
        Node reReverseSecondHead = headSecond;

        // Step 3: Compare the first half and the reversed second half side-by-side 👥
        while (head != null && headSecond != null) {
            // If values don't match, it's not a palindrome! Break out early ❌
            if (head.value != headSecond.value) {
                break;
            }
            // Move both pointers forward 👉
            head = head.next;
            headSecond = headSecond.next;
        }

        // Step 4: Re-reverse the second half to restore the original list structure 🛠️
        reverseType2(reReverseSecondHead);

        // Step 5: If we reached the end of either half, it means all compared values matched! 🎉
        return head == null || headSecond == null;
    }

    //https://leetcode.com/problems/reorder-list/description/
    //
    public void reorderList(Node head) {
        // 🛑 Base Case: If the list is empty or has only one node, it's already "reordered"
        if (head == null || head.next == null) {
            return;
        }

        // 🏁 Pointer 1: Starts at the very beginning (head) of the list
        Node first = head;

        // 📍 Find the middle of the list to divide it into two halves
        Node mid = middleNode(head);

        // 🔄 Reverse the second half of the list starting from the middle.
        // Why? We want a pointer to start at the absolute end and move towards the middle.
        // Since this is a singly linked list (we can't go backwards), reversing the entire
        // second half allows us to easily traverse "backwards" from the original end!
        Node second = reverseType2(mid);

        // 🔀 The Shuffle / Weave Phase:
        // Now we have 'first' moving forward towards the middle, and 'second'
        // moving "backward" (thanks to the reversal) towards the middle.
        while (first != null && second != null) {

            // 1️⃣ Connect the current node of the first half to the current node of the second half
            Node temp = first.next; // Save the next node in the first half before we break the link
            first.next = second;    // Point 'first' to 'second'
            first = temp;           // Move the 'first' pointer one step forward

            // 2️⃣ Connect the current node of the second half to the NEXT node in the first half
            temp = second.next;     // Save the next node in the second half before we break the link
            second.next = first;    // Point 'second' to the newly updated 'first'
            second = temp;          // Move the 'second' pointer one step forward
        }

        // ✂️ Cleanup: Terminate the list to prevent any infinite cycles/loops
        // If 'first' is not null, it means we are at the very last node of our new shuffled list.
        if (first != null) {
            first.next = null;
        }
    }

    // FaceBook, Twitter, Google: https://leetcode.com/problems/rotate-list/
    public Node rotateRight(Node head, int k) {
        // 1. Edge Case Check 🛑
        // If the list is empty (null), has only one node, or no rotations are needed (k <= 0),
        // nothing changes. We can return the head immediately.
        if (k <= 0 || head == null || head.next == null) {
            return head;
        }

        // 2. Measure the List Length & Find the Tail 📏
        // We start at the head with a length of 1 and traverse to the absolute last node.
        Node last = head;
        int length = 1;
        while (last.next != null) {
            last = last.next;
            length++; // Counts total nodes in the list
        }

        // 3. Connect Tail to Head (Make it a Circle) 🔄
        // Connecting the last node's next pointer back to the head creates a circular linked list.
        // This allows us to easily pick a new starting point (head) anywhere in the original list.
        last.next = head;

        // 4. Handle Large 'k' Values Using Modulo 🧮
        // If k is greater than the length of the list, rotating 'length' times brings us right back
        // to the start. Doing 'k % length' strips away unnecessary full-circle rotations.
        // Example: If length = 5 and k = 7, rotating 7 times is identical to rotating 2 times (7 % 5 = 2).
        int rotations = k % length;

        // 5. Calculate Skip Distance 🚶‍♂️
        // To rotate *right* by 'rotations', we need to move the split point *forward* from the head.
        // The new tail will be located exactly 'length - rotations' nodes from the starting head.
        // Example: length = 5, rotations = 2 -> skip = 3. The 3rd node becomes our new tail.
        int skip = length - rotations;

        // 6. Traverse to the New Tail Node 🔍
        // We start at the head and jump forward 'skip - 1' times to land exactly ON the new tail node.
        Node newLast = head;
        for (int i = 0; i < skip - 1; i++) {
            newLast = newLast.next;
        }

        // 7. Break the Circle & Establish the New Head ✂️
        // The node immediately following our 'newLast' becomes the brand new head of the rotated list.
        head = newLast.next;

        // Sever the circular connection here to officially make this node the new end (tail) of the list.
        newLast.next = null;

        // 8. Return the freshly rotated list! 🏁
        return head;
    }
    private class Node {
        int value;
        Node next;
        public Node(int value) {
            this.value = value;
        }
        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

}

