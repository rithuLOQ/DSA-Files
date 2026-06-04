public class bubbleSortinLL {
    private ListNode head;
    private ListNode tail;
    private int size=0;
    public bubbleSortinLL(){
        this.size=0;
    }
    public ListNode get(int index) {
        ListNode node = head;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node;
    }
    public void display(){
        System.out.print("All Values: ");
        ListNode temp=head;
        while (temp!=null){
            System.out.print(temp.value+" -> ");
            temp=temp.next;
        }
        System.out.println("END");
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
    //To understand this bubble sort. check the bubble sort code in recursion folder
    //and https://youtu.be/70tx7KcMROc?t=5469&si=5BdmzlpYbPVCvjgk this part of video
    //or the LinkedListQuestions pdf
    public void bubbleSort(int row,int col){
        if (row==0){
            return;
        }
        if (row>col){
            ListNode first=get(col);
            ListNode second=get(col+1);
            if (first.value > second.value) {
                // swap
                if (first == head) {
                    head = second;
                    first.next = second.next;
                    second.next = first;
                } else if (second == tail) {
                    ListNode prev = get(col - 1);
                    prev.next = second;
                    tail = first;
                    first.next = null;
                    second.next = tail;
                } else {
                    ListNode prev = get(col - 1);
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
    }

        private class ListNode{
            private int value;
            private ListNode next;
            public ListNode(int value) {
                this.value = value;
            }
            public ListNode(int value, ListNode next) {
                this.value = value;
                this.next = next;
            }
    }

void main() {
}
