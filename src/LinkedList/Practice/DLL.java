package LinkedList.Practice;

public class DLL {
    class Node{
        int val;
        Node prev;
        Node next;
        public Node(Node next, Node prev, int val){
            this.next = next;
            this.val = val;
            this.prev = prev;
        }
        public Node(int val){
            this.val = val;
        }
    }
}
