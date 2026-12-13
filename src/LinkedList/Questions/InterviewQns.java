package LinkedList.Questions;






//Some questions are in Singly.LL file too


import LinkedList.SinglyLL.LL;

import java.util.List;

public class InterviewQns {
    private ListNode head;
    private ListNode tail;
    private int size=0;
    // https://leetcode.com/problems/linked-list-cycle
    // Amazon and Microsoft
    public boolean hasCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        //To find the cycle, were moving the fast and slow pointer. fast moves 2 nodes ahead but slow pointer moves one by one.
        //When the fast pointer.next is not null then there is cycle exist because cycle doesn't have null as next
        //and as the slow moves one by one and fast moves 2 nodes then at a point of time there is definite chance where both meets
        //this meeting proves that the cycle exits
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            //Checks if they meet for infinite tym.
            if (fast == slow) {
                return true;
            }
        }
        return false;
    }
    //this finds the length of the cycle using the same technique where hasCycle(ListNode head) function works.
    //After the fast and slow met, we know that they are present in cycle. soo, moving the slow pointer one by one until it meets the fast pointer
    //which is present in the node where they met. and once the fast pointer is met then return the count value
    public int lengthCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow) {
                // calculate the length
                ListNode temp = slow;
                int length = 0;
                //do while because temp is already equals to slow which will not allow to run the loop because of the condition.
                //soo in do while the loop runs once without checking the condition by the time
                //the temp becomes temp.next
                do {
                    temp = temp.next;
                    length++;
                } while (temp != slow);
                return length;
            }
        }
        return 0;
    }
    //https://youtu.be/70tx7KcMROc?t=3833&si=2ZNzvhC8oG4fT0I5
    //Watch this section for better understanding
    // https://leetcode.com/problems/linked-list-cycle-ii/
    public ListNode detectCycle(ListNode head) {
        int length = 0;

        ListNode fast = head;
        ListNode slow = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow) {
                length = lengthCycle(slow);
                break;
            }
        }

        if (length == 0) {
            return null;
        }

        // find the start node
        ListNode f = head;
        ListNode s = head;

        while (length > 0) {
            s = s.next;
            length--;
        }

        // keep moving both forward and they will meet at cycle start
        while (f != s) {
            f = f.next;
            s = s.next;
        }
        return s;
    }
    // Google: https://leetcode.com/problems/happy-number/
    /**
     * LeetCode 202: Happy Number
     *
     * A happy number is a number where replacing it with the sum of the squares of its digits
     * repeatedly eventually leads to 1. If it loops endlessly in a cycle that excludes 1,
     * it is not a happy number.
     *
     * Time Complexity: O(log n) - The number of digits drops logarithmically.
     * Space Complexity: O(1) - Constant space because we use pointers instead of a HashSet! 🧠
     */
    public boolean isHappy(int n) {
        // Initialize two pointers at the starting number.
        // 'slow' moves 1 step at a time. 'fast' moves 2 steps at a time.
        int slow = n;
        int fast = n;

        // We use a do-while loop because both pointers start at 'n'.
        // Using a regular while loop would fail immediately since slow == fast initially.
        do {
            // Slow pointer computes the next value once (1 step)
            slow = findSquare(slow);

            // Fast pointer computes the next value twice (2 steps)
            fast = findSquare(findSquare(fast));

        } while (slow != fast); // If there's a cycle, the fast pointer will eventually catch up to slow.

        // Out of the loop means slow and fast met.
        // If they met at 1, it means the cycle is just 1 -> 1 -> 1, so it's a Happy Number! 🎉
        if (slow == 1) {
            return true;
        }

        // If they met at any other number (like 4), it means we are trapped in an infinite cycle. ❌
        return false;
    }

    /**
     * Helper function to extract digits and calculate the sum of their squares.
     * Example: if number = 19 -> (9^2) + (1^2) = 81 + 1 = 82
     */
    private int findSquare(int number) {
        int ans = 0;

        // Loop until all digits are extracted and processed
        while (number > 0) {
            // 1. Get the last digit using the modulo operator (%)
            int rem = number % 10;

            // 2. Square the digit and add it to our running total
            ans += rem * rem;

            // 3. Remove the last digit from the number using integer division (/)
            number /= 10;
        }

        return ans;
    }

    // https://leetcode.com/problems/middle-of-the-linked-list/submissions/
    /**
     * LeetCode 876: Middle of the Linked List
     *
     * This approach uses two pointers moving at different speeds to find the midpoint
     * in a single traversal (One-Pass).
     *
     * Time Complexity: O(n) - Where n is the number of nodes. We traverse the list once.
     * Space Complexity: O(1) - In-place tracking using only two reference pointers. 💡
     */
    public ListNode middleNode(ListNode head) {
        // Edge case check: If the list is empty or has only one node,
        // that node is automatically the middle.
        if (head == null || head.next == null) {
            return head;
        }

        // Initialize both pointers at the start (head) of the linked list.
        ListNode s = head; // Slow pointer (Tortoise) -> Moves 1 node per iteration
        ListNode f = head; // Fast pointer (Hare)    -> Moves 2 nodes per iteration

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
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if(headA == null || headB == null){
            return null;
        }
        ListNode pA = headA;
        ListNode pB = headB;

        while (pA != pB){
            pA = (pA == null) ? headB : pA.next;
            pB = (pB == null) ? headA : pB.next;
        }
        return pA;
    }
    public static ListNode removeElements(ListNode head, int val) {
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode ptr=dummy;
        ptr.next=head;
        while (ptr.next!=null && ptr!=null) {
            if (ptr.next.val == val){
                ptr.next=ptr.next.next;
            }
            else {
                ptr=ptr.next;
            }
        }
        return dummy.next;
    }
    public void insertFirst(int val){
        //Here the node is added at first (ie) from LHS
        //So the tail remains the same as it is defined once but the head moves left as each node gets added
        ListNode node=new ListNode(val);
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
        ListNode node = new ListNode(val);
        tail.next = node;
        tail = node;
        size++;
    }
    public void display(){
        System.out.print("All Values: ");
        ListNode temp=head;
        while (temp!=null){
            System.out.print(temp.val+" -> ");
            temp=temp.next;
        }
        System.out.println("END");
    }
    //https://leetcode.com/problems/insert-greatest-common-divisors-in-linked-list/submissions/2014530206/
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        // 🛑 Base Case: If the list is empty or has only one node,
        // there are no pairs to insert a GCD between, so just return it.
        if (head == null || head.next == null) {
            return head;
        }

        // 📍 Initialize two pointers: 'f' (first) and 's' (second)
        // they will look at adjacent nodes in the list.
        ListNode f = head;
        ListNode s = head.next;

        // 🔄 Loop through the list as long as we have a valid pair of nodes
        while (f != null && s != null) {
            // 🆕 1. Create a new empty node to hold the GCD value
            ListNode temp = new ListNode();

            // 🧮 2. Calculate the GCD of the two nodes and store it in temp
            temp.val = findGCD(f.val, s.val);

            // 🔗 3. Insert temp between 'f' and 's'
            f.next = temp;   // Connect the first node to the new GCD node
            temp.next = s;   // Connect the new GCD node to the second node

            // 🚶‍♂️ 4. Move the pointers forward for the next iteration
            f = s;           // 'f' jumps to the original second node
            s = s.next;      // 's' moves to the node after that
        }

        // 🏁 Return the head of the newly modified list
        return head;
    }

    // 🧮 Helper function to calculate the Greatest Common Divisor
// Uses the efficient Euclidean Algorithm (Repeated Subtraction/Remainder)
    public static int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;   // Keep track of the current value of 'b'
            b = a % b;      // 'b' becomes the remainder of a divided by b
            a = temp;       // 'a' takes the old value of 'b'
        }
        return a;           // When 'b' becomes 0, 'a' holds the GCD
    }
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int num1=0;
        int num2=0;
        ListNode f=l1;
        ListNode s=l2;
        while (f!=null){
            num1=num1*10;
            num1+=f.val;
            f=f.next;
        }
        while (s!=null){
            num2=num2*10;
            num2+=s.val;
            s=s.next;
        }
        int temp=0;
        while (num1<0){
            temp*=10;
            temp=temp+(num1%10);
            num1=num1/10;
        }
        num1=temp;
        temp=0;
        while (num2<0){
            temp*=10;
            temp=temp+(num2%10);
            num2=num2/10;
        }
        num2=temp;
        int addition=num1+num2;
        return head;
    }
    //https://leetcode.com/problems/partition-list/submissions/2016960100/?envType=problem-list-v2&envId=d515v6rd
    public ListNode partition(ListNode head, int x) {
        // 1. CREATE DUMMY ANCHORS ⚓
        // We create these "fake" nodes to serve as fixed starting points for our two chains.
        // This saves us from writing annoying 'if-else' checks for whether the lists are empty.
        ListNode smallHead = new ListNode(0); // Permanent anchor for the 'less-than x' list
        ListNode largeHead = new ListNode(0); // Permanent anchor for the 'greater-than or equal to x' list

        // 2. CREATE MOVER POINTERS 🏃‍♂️
        // These pointers start at the anchors and will move forward as we add nodes to each list.
        ListNode smallCurrent = smallHead;
        ListNode largeCurrent = largeHead;

        // 3. TRAVERSE THE ORIGINAL LIST 🗺️
        // 'curr' will be our scout, walking through the original linked list from start to finish.
        ListNode curr = head;
        while (curr != null) {

            // Case A: The current node's value is strictly LESS than x 🔽
            if (curr.val < x) {
                // Connect the end of our small list to the current node
                smallCurrent.next = curr;
                // Move the small list's tracker forward onto this newly added node
                smallCurrent = smallCurrent.next;
                // Move our main scout forward to the next node in the original list
                curr = curr.next;
            }
            // Case B: The current node's value is GREATER THAN OR EQUAL to x 🔼
            else {
                // Connect the end of our large list to the current node
                largeCurrent.next = curr;
                // Move the large list's tracker forward onto this newly added node
                largeCurrent = largeCurrent.next;
                // Move our main scout forward to the next node in the original list
                curr = curr.next;
            }
        }

        // 4. CLEAN UP AND STITCH THE LISTS 🪡

        // Crucial step! The last node in the large list might still be pointing to something
        // from the original list, which could cause a nasty infinite loop cycle 🔄.
        // We set its .next to null to officially "ground" the end of our final list.
        largeCurrent.next = null;

        // Connect the end of the small list to the absolute beginning of the real large list.
        // We use 'largeHead.next' because 'largeHead' itself is just our dummy node (0).
        smallCurrent.next = largeHead.next;

        // 5. RETURN THE RESULT 🎁
        // The actual partitioned list starts right after our small dummy node.
        head = smallHead.next;
        return head;
    }
    public ListNode insertionSortList(ListNode head) {
        ListNode dummy=head;
        int count=0;
        while (dummy!=null){
            count++;
            dummy=dummy.next;
        }
        for (int i = 0; i < count; i++) {
            ListNode first=head;
            ListNode second=head.next;
            ListNode temp=second.next;
            ListNode prev=new ListNode(0);
            prev.next=head;
            while (first!=null&&second!=null){
                if (first.val>second.val){
                    temp= second.next;
                    second.next=first;
                    first.next=temp;
                    prev.next=second;
                    prev=second;
                    second=temp;
                }
                else {
                    first=first.next;
                    second=second.next;
                }
            }
        }
        return head;
    }
    //https://leetcode.com/problems/merge-nodes-in-between-zeros/description/?envType=problem-list-v2&envId=d515v6rd
    public ListNode mergeNodes(ListNode head) {
        // 1. Create a dummy node to act as the starting anchor of our new list.
        // This helps us avoid handling edge cases for the very first node.
        ListNode newList = new ListNode(0);

        // tempHead will stay at the beginning of our new list so we can return it at the end.
        ListNode tempHead = newList;

        // 2. Start traversing from the node AFTER the initial head,
        // because the problem guarantees the first node's value is always 0.
        ListNode pass = head.next;

        // i will act as our running sum accumulator between the zero nodes.
        int i = 0;

        // 3. Loop through the original linked list until we reach the end.
        while (pass != null) {

            if (pass.val != 0) {
                // If the current node is NOT a zero, add its value to our running sum.
                i += pass.val;
            }
            else {
                // If we hit a zero, it means we've reached the end of a block!

                // Create a new node containing the total accumulated sum.
                ListNode temp = new ListNode(i);

                // Link our new list to this freshly created sum node.
                newList.next = temp;

                // Move our new list pointer forward to the node we just added.
                newList = newList.next;

                // Explicitly set the next pointer to null to properly terminate the list for now.
                newList.next = null;

                // Reset our running sum accumulator to 0 for the next block of nodes.
                i = 0;
            }

            // Move to the next node in the original list.
            pass = pass.next;
        }

        // 4. Since tempHead is our dummy node (value 0),
        // tempHead.next points to the actual first sum node we created.
        head = tempHead.next;

        // Return the head of our newly constructed merged list. ✅
        return head;
    }
    //https://leetcode.com/problems/odd-even-linked-list/
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode odd=head;
        ListNode even=head.next;
        ListNode evenHead=even;
        while (even!=null&&even.next!=null){
                odd.next=even.next;
                odd=odd.next;
                even.next=odd.next;
                even=even.next;
        }
            odd.next=evenHead;
        return head;
    }
    //https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/description/
    public ListNode deleteDuplicates(ListNode head) {
        // 🛑 BASE CASE: If the list is completely empty or only has one node,
        // there are absolutely no duplicates possible. Return it immediately.
        if (head == null || head.next == null) return head;

        // 🛠️ DUMMY NODE SETUP: Create a fake node pointing to the head.
        // This protects us if the original head node itself needs to be deleted.
        ListNode prev = new ListNode(0);
        ListNode prevHead = prev; // Keep track of the starting point to return at the end
        prev.next = head;

        // 📍 POINTER INITIALIZATION: Setting up our two scanning pointers
        ListNode current = head;
        ListNode next = current.next; // Safe to call because of the base case check above
        int temp = 0; // Temporary container to remember the duplicate value we want to delete

        // 🔄 OUTER LOOP: Keep scanning as long as we have valid nodes to compare
        while (current != null && next != null){

            // 🟩 CASE 1: The current node and next node have DIFFERENT values
            if (current.val != next.val){
                // This means 'current' is a safe, unique node!
                // We connect our 'prev' pointer directly to it.
                prev.next = current;

                // Slide all three pointers forward by one step to continue scanning
                prev = prev.next;
                current = current.next;
                next = next.next;
            }
            // 🟥 CASE 2: A DUPLICATE IS FOUND! (current.val == next.val)
            else {
                // Save the duplicate value in 'temp' so we know what to look out for
                temp = current.val;

                // 🌀 INNER LOOP: Keep skipping nodes as long as they match the duplicate value
                while (current != null && current.val == temp){
                    current = current.next; // Advance current to skip the duplicate

                    // Safely advance 'next' only if it hasn't reached the end of the list yet
                    if (next != null) {
                        next = next.next;
                    }
                }
                // NOTE: After this inner loop finishes, 'current' is either sitting on a
                // brand new unique value, or it has reached the very end of the list (null).
            }
        }

        // ✂️ TAIL CLEANUP: If the list ended on a duplicate sequence (e.g., [1, 2, 3, 3]),
        // 'current' becomes null, but 'prev' is still linked to the first duplicate node.
        // We update 'prev.next' to 'current' (which is null) to cleanly chop off the duplicates.
        prev.next = current;

        // 🏁 FINISH LINE: Move head to the actual start of the filtered list and return it
        head = prevHead.next;
        return head;
    }

    //https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/description/?envType=daily-question&envId=2026-06-15
    public ListNode deleteMiddle(ListNode head) {
        // ==========================================
        // 1. SAFETY SHIELD / EDGE CASES
        // ==========================================
        // If the list is completely empty (head == null)
        // OR if there is only one single node in the entire list (head.next == null),
        // then removing the "middle" element leaves us with nothing.
        // We return null immediately. This prevents NullPointerExceptions (NPEs) later!
        if (head == null || head.next == null) {
            return null;
        }

        // ==========================================
        // 2. POINTER INITIALIZATION
        // ==========================================
        // The Classic Tortoise and Hare approach:
        ListNode slow = head; // Moves 1 step at a time. Will land exactly on the middle node.
        ListNode fast = head; // Moves 2 steps at a time. Used to find the end of the list.

        // The "Chaser" Node:
        // We create a fake 'dummy' node that sits right before the head.
        // We attach 'temp' to it. This ensures 'temp' always trails exactly ONE step behind 'slow'.
        // Why? To delete 'slow', we need to change the pointer of the node right BEFORE it!
        ListNode temp = new ListNode(0);
        temp.next = slow;

        // ==========================================
        // 3. THE FAST & SLOW MARCH (THE LOOP)
        // ==========================================
        // CRITICAL CONDITION: We check 'fast != null' (for even-length lists)
        // AND 'fast.next != null' (for odd-length lists).
        // If we skip the 'fast.next != null' check, doing 'fast.next.next' on the last node
        // would try to read properties of 'null', crashing the program with an NPE! 💥
        while (fast != null && fast.next != null) {
            fast = fast.next.next; // Hare leaps forward 2 steps
            slow = slow.next;      // Tortoise walks forward 1 step
            temp = temp.next;      // Chaser follows behind slow 1 step
        }

        // ==========================================
        // 4. THE DELETION SURGERY
        // ==========================================
        // Once the loop stops:
        // 'slow' is pointing exactly at the middle node we want to get rid of.
        // 'temp' is pointing at the node directly before the middle node.

        // Reroute temp's next pointer to skip over 'slow' and link directly to 'slow.next'.
        temp.next = slow.next;

        // Isolate the deleted node completely by severing its remaining link (Good Practice ✂️)
        slow.next = null;

        // Return the starting point of our freshly modified list!
        return head;
    }
    public InterviewQns(){
        this.size=0;
    }
    static class ListNode {
        int val;
        ListNode next;

        public ListNode() {
        }

        ListNode(int x) {
            val = x;
            next = null;
        }
    }
}
