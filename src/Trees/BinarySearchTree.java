package Trees;

public class BinarySearchTree {
    public static void main(String[] args) {
        iterativePostOrder root= new iterativePostOrder(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.left=new Node(6);
        root.right.right=new Node(7);

        System.out.print("In-Order: ");
        root.inOrder(root);
        System.out.print("Null");
        System.out.println();

        System.out.print("Pre-Order: ");
        root.preOrder(root);
        System.out.print("Null");
        System.out.println();

        System.out.print("Post-Order: ");
        root.postOrder(root);
        System.out.print("Null");
        System.out.println();

        //Level order traversal of a binary tree
        System.out.println(root.levelOrder(root));

        System.out.println(root.iterativePostOrder(root));

    }
}
