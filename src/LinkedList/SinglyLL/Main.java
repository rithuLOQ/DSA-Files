package LinkedList.SinglyLL;

public class Main {
    //merging two sorted list

    public static void main(String[] args) {
        LL linkedList=new LL();
        //Inserting at first
        linkedList.insertFirst(3);
        linkedList.insertFirst(5);
        linkedList.insertFirst(7);
        linkedList.insertFirst(6);
        linkedList.insertFirst(4);

        //Inserting at last
        linkedList.insertLast(90);

        //Inserting at target index
        linkedList.insertIndex(9,3);

        //Getting the target
        System.out.println(linkedList.getValue(3));
        System.out.println();

        //Display Function
        linkedList.display();


        //Deleting from first
        System.out.println();
        linkedList.deleteFirst();

        //Deleting from last
        System.out.println();
        linkedList.deleteLast();

        //Deleting from last type 2
        System.out.println();
        linkedList.deleteLast2();

        //Deleting by giving the index number
        System.out.println();
        linkedList.deleteIndex(2);

        //Finding a element
        System.out.println();
        System.out.println("Index of value: " + linkedList.find(9));

        System.out.println();
//        linkedList.insertIndexRecursion(77,0);
        linkedList.insertRec(77,1);
        linkedList.display();

        //Testing the merging two sorted list question
        System.out.println( );
        System.out.println("Testing the merging two sorted list question");
        LL first = new LL();
        LL second= new LL();

        first.insertLast( 1);
        first.insertLast( 3);
        first.insertLast( 5);
        second.insertLast( 1);
        second.insertLast( 2);
        second.insertLast( 9);
        second.insertLast( 14);

        LL ans = LL.merge(first, second);
        ans.display();

        //Reversing the ans in type 1, where ans.returninghead() returns the head of ans LL
        ans.reverseType2(ans.returninghead());
        ans.display();
    }
}
