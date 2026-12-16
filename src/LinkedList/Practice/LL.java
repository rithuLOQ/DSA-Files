package LinkedList.Practice;

import Search.LinearSearch;

public class LL {
    private Node head;
    private Node tail;
    private int size = 0;
    public LL(){
        this.size = 0;
    }
    public Node returnHead(){
        return head;
    }
    public void display(){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.print("END");
    }
    public void insertFirst(int val){
        Node temp = new Node(val);
        temp.next = head;
        head = temp;
        if (tail == null){
            tail = head;
        }
        size++;
    }
    public void insertLast(int val){
        Node temp = new Node(val);
        if (head == null){
            head = temp;
            tail = head;
        }
        else {
            tail.next = temp;
            tail = temp;
        }
    }
    public void insertAtIndex(int val, int index){
        if (head == null){
            insertFirst(val);
        }
        if (tail == null){
            insertLast(val);
        }
        Node node = new Node(val);
        Node temp = head;
        for (int i = 0; i < index - 1; i++) {
            temp = temp.next;
        }
        node.next = temp.next;
        temp.next = node;
    }
    public void insertIndexUsingRecusrsion(int val, int index){
        insertAtIndex(head, val, index);
    }

    private void insertAtIndex(Node indexing, int val, int index) {
        if (index == 1){
            Node node = new Node(val, indexing.next);
            indexing.next = node;
            return;
        }
        insertAtIndex(indexing.next, val, index - 1);
    }

    public void deleteFirst(){
        if (head == null){
            return;
        }
        head = head.next;
        if (head == null){
            tail = null;
        }
        size--;
    }

    public void deleteLast(){
        Node temp = head;
        while (temp.next.next != null){
            temp = temp.next;
        }
        temp.next = null;
        size--;
    }

    public int get(int index){
        Node temp = head;
        for (int i = 1; i < index; i++) {
            temp = temp.next;
        }
        return temp.value;
    }

    public Node removeDuplicate(Node node){
        if (node == null){
            return node;
        }
        Node head = node;
        while (node.next != null){
            if (node.value == node.next.value){
                node.next = node.next.next;
            }
            else {
                node = node.next;
            }
        }
        return head;
    }

    Node merge(Node list1, Node list2){
        Node dummyHead = new Node();
        Node tail = dummyHead;
        while (list1 != null && list2 != null){
            if (list1.value < list2.value){
                tail.next = list1;
                list1 = list1.next;
                tail = tail.next;
            }
            else {
                tail.next = list2;
                list2 = list2.next;
                tail = tail.next;
            }
        }
        tail.next = (list1 == null) ? list2 : list1;
        return dummyHead.next;
    }

    void reverse(Node node){
        if (node.next == null)
        {
            head = node;
            return;
        }
        reverse(node.next);
        tail.next = node;
        tail = node;
        tail.next = null;
    }

    //3 Pointer
    Node reverseType2(Node node){
        Node prev = null;
        Node present = head;
        present = tail;
        Node after = present.next;
        while (present != null){
            present.next = prev;
            prev = present;
            present = after;
            if (after != null){
                after = after.next;
            }
        }
        head = prev;
        return head;
    }

    class Node{
        int value;
        Node next;
        public Node(int val){
            this.value = val;
        }
        public Node(int val, Node next){
            this.value = val;
            this.next = next;
        }

        public Node() {}
    }
}
