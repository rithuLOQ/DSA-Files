package Trees.Kunal;

public class binarySearchTree {
    public binarySearchTree() {
    }

    private class Node{
        Node left;
        Node right;
        int height;
        int val;
        public Node(int val) {
            this.val=val;
        }
    }
    private Node root;
    public int height(Node node){
        if (node==null){
            return -1;
        }
        return node.height;
    }
    public boolean isEmpty(){
        return root==null;
    }
    // Public method that the user calls to insert a new value into the tree
    public void insert(int val){
        // Starts the recursive insertion from the root and updates the root reference
        root = insert(val, root);
    }

    // Private helper method that handles the recursive insertion and structure updates
    private Node insert(int val, Node node) {
        // BASE CASE: If we reach a null spot, we've found the correct insertion point!
        if (node == null){
            node = new Node(val); // Create the new node with the given value
            return node;          // Return this new node to link it to its parent
        }

        // RECURSIVE CASE 1: If the value to insert is smaller than the current node's value
        if (val < node.val){
            // Move to the left subtree and assign the result back to node.left
            node.left = insert(val, node.left);
            //System.out.println("The value to the left of "+node.val+" is "+node.left.val);
        }
        //Since display functiion is used this is not required
        // RECURSIVE CASE 2: If the value to insert is greater than the current node's value
        if (val > node.val){
            // Move to the right subtree and assign the result back to node.right
            node.right = insert(val, node.right);
            //Since display functiion is used this is not required
            //System.out.println("The value to the right of "+node.val+" is "+node.right.val);

        }


        // HEIGHT UPDATE: As the recursion unwinds, update the height of the current node.
        // It takes the maximum height between its left and right children, then adds 1 for itself.
        node.height = Math.max(height(node.left), height(node.right)) + 1;

        // Return the current node pointer back up the call stack to maintain the tree links
        return node;
    }
    public boolean balanced(){
        return balanced(root);
    }

    private boolean balanced(Node node) {
        //Refer page 13L
        return Math.abs(height(node.left)-height(node.right))<=1 && balanced(node.left)&&balanced(node.right);
    }
    public void display(){
        display(root,"Root Node: ");
    }

    private void display(Node node, String content) {
        if (node==null){
            return;
        }
        System.out.println(content+node.val);
        display(node.left,"Left child of "+node.val+" is ");
        display(node.right,"Right child of "+node.val+" is ");
    }

    public void populate(int[] nums){
        for (int i = 0; i < nums.length; i++) {
            insert(nums[i]);
        }
    }
    public void selfBalance(int[] arr){
        selfBalance(arr,0,arr.length);
    }

    private void selfBalance(int[] arr, int start, int end) {
        if (start>=end){
            return;
        }
        int mid=(start+end)/2;
        insert(arr[mid]);
        selfBalance(arr,start,mid);
        selfBalance(arr,mid+1,end);
    }
}
