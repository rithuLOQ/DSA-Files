package LinkedList.DoublyLL;

public class DLL {
    private Node head;
    private Node tail;
    private int size=0;
    public void insertFirst(int val){
        Node node=new Node(val);
        node.next=head;
        node.prev=null;
        if (head!=null){
            head.prev=node;
            tail=head;
        }
        head=node;
        size++;
    }

    //This function returns the value of head and tail just to verify
    public void tailHeadVal(){
        System.out.println("Tail Value: " + tail.value);
        System.out.println("Head Value: " + head.value);
    }

    public void insertLast(int val){
        Node node=new Node(val);
        if (head==null){
            head=node;
            node.prev=null;
            node.next=null;
        }
        else {
            Node last=head;
            while (last.next!=null){
                last=last.next;
            }
            last.next=node;
            node.prev=last;
        }
    }

    //In this function we have to mention after which element out target element should be inserted
    public void insertAfter(int after,int val){
        //this finds the previous element of target element
        Node previous=find(after);
        Node node=new Node(val);
        node.next=previous.next;
        node.prev=previous;
        previous.next=node;
        //This condition is because the last node points to null.
        //null can't be treated like node right. thats why
        if (node.next!=null){
            node.next.prev=node;
        }
    }
    public void display(){
        System.out.print("All Values: ");
        Node temp=head;
        Node last=temp;
        while (temp!=null){
            System.out.print(temp.value+" -> ");
            last=temp;
            temp=temp.next;
        }
        System.out.println("END");
        //What last node does?
        //First it is assign to temp which is head initially
        //Then after each iteration of while loop it passes through every node in LL
        //When the loop ends the last points to the last node which is tail
        //Using the last.prev we are moving backwards until the head
        //Stop condition is last.prev==null because as it moves towards head the head.prev==null (ie) there is no element above the head
        System.out.println("---PRINT IN REVERSE---");
        System.out.print("All Values: ");
        while (last!=null){
            System.out.print(last.value+" -> ");
            last=last.prev;
        }
        System.out.println("START");
    }
    public Node find(int val){
        Node temp=head;
        while (temp!=null){
            if (temp.value == val) {
                return temp;
            }
            temp=temp.next;
        }
        return null;
    }
    private class Node{
        private int value;
        private Node prev;
        private Node next;

        public Node(Node next, Node prev, int value) {
            this.next = next;
            this.prev = prev;
            this.value = value;
        }

        public Node(int value) {
            this.value = value;
        }
    }
}
