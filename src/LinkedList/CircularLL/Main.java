package LinkedList.CircularLL;

public class Main {
    public static void main(String[] args) {
        CLL circularLL=new CLL();
        circularLL.insertFirst(3);
        circularLL.insertFirst(4);
        circularLL.insertFirst(5);
        circularLL.insertFirst(6);
        circularLL.insertFirst(7);
        circularLL.insertFirst(8);
        circularLL.display();

        //Deleting a value from circle
        circularLL.delete(8);
        System.out.println();
        circularLL.display();
    }
}
