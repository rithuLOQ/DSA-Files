package LinkedList.DoublyLL;

public class Main {
    public static void main(String[] args) {
        DLL doubleLL=new DLL();
        doubleLL.insertFirst(5);
        doubleLL.insertFirst(6);
        doubleLL.insertFirst(7);
        doubleLL.insertLast(8);
        doubleLL.insertAfter(7,77);
        doubleLL.display();
//        doubleLL.tailHeadVal();
    }
}
