package LinkedList.Questions;

import LinkedList.SinglyLL.LL;

public class RemoveDuplicate {
    private Node head;
    private Node tail;
    private int size=0;

    public RemoveDuplicate() {
        size++;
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
    private class Node{
        private int value;
        private Node next;
        public Node(int value) {
            this.value = value;
        }
        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }
}
