package LinkedList.CircularLL;

public class CLL {
    private Node head;
    private Node tail;
    private int size=0;
    public void insertFirst(int val){
        Node node=new Node(val);
        if (head==null){
            head=node;
            tail=node;
        }
        else {
            node.next=head;
            tail.next=node;
            head=node;
        }
    }
    public void delete(int val){
        Node temp=head;
        //This if statement is added because to find if the value to be deleted is head itself
        if (temp.value==val){
            head=head.next;
            tail.next.next=null;
            tail.next=head;
        }
        else {
            do {
                //Checking with temp.next.value because if we check temp.value then
                // They would have get stuck in node that we gonna delete
                // we will know the next node of the deletion node but we don't know previous node of the deletion node
                // so we can't point the next pointer of previous node to the next node of deletion node
                //In order to remove the deletion node from the circle
                if (temp.next.value == val) {
                    Node newTemp = temp.next.next;
                    temp.next.next = null;
                    temp.next = newTemp;
                }
                temp = temp.next;
            } while (temp != head);
        }
    }
    public void display(){
        System.out.print("All Values: ");
        Node temp=head;
        do {
            System.out.print(temp.value + " -> ");
            temp=temp.next;
        }while (temp!=head);
        System.out.print("END");
    }
    private class Node{
        private int value;
        private Node next;

        public Node(int value) {
            this.value = value;
        }

        public Node(Node next, int value) {
            this.next = next;
            this.value = value;
        }
    }
}
