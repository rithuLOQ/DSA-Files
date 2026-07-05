package Trees.Kunal;

import java.util.*;

public class BFS extends binaryTree{
    public BFS() {
    }

    public void bfsDisplay(){
        Queue<Node> queue=new LinkedList();
        queue.add(super.root);
        BFS(queue);
    }
    private void BFS(Queue queue){
        Node node = (Node) queue.poll();
        if (node==null){
            return;
        }
        System.out.print(node.val+" -> ");
        queue.add(node.left);
        queue.add(node.right);
        BFS(queue);
    }

    // https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/description/
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        // Initialize the final list that will store the values of all levels
        List<List<Integer>> finalList = new ArrayList<>();

        // Edge case: If the tree is empty, return the empty final list immediately
        if (root == null) {
            return finalList;
        }

        // Initialize a queue to manage the standard Breadth-First Search (BFS) traversal
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        // Boolean flag to track the direction of traversal for the current level
        // true = left to right, false = right to left
        Boolean lefttoRight = true;

        // Process the tree level by level until the queue is empty
        while (!queue.isEmpty()) {
            // Capture the number of nodes at the current level
            int queueSize = queue.size();

            // List to store the node values of the current level
            List<Integer> singleLevelList = new ArrayList<>();

            // Iterate through all nodes belonging to the current level
            for (int i = 0; i < queueSize; i++) {
                // Remove the front node from the queue
                TreeNode node = queue.poll();

                // Determine insertion order based on the direction flag
                if (lefttoRight) {
                    // Left-to-right: Append to the end of the list (normal order)
                    singleLevelList.add(node.val);
                } else {
                    // Right-to-left: Insert at the front (index 0) to reverse the order
                    singleLevelList.add(0, node.val);
                }

                // Add child nodes to the queue for the next level processing
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }

            // Append the completed level list to the final result list
            finalList.add(singleLevelList);

            // Alternate the direction flag for the next level
            lefttoRight = !lefttoRight;
        }

        return finalList;
    }

    //kunal approach by me
    public List<List<Integer>> zigzagLevelKunal(TreeNode root){
        List<List<Integer>> finalList = new ArrayList<>();
        if (root == null) {
            return finalList;
        }
        Deque<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        Boolean lefttoRight = true;
        while (!queue.isEmpty()) {
            int queueSize = queue.size();
            List<Integer> singleLevelList = new ArrayList<>();
            for (int i = 0; i < queueSize; i++) {
                if (lefttoRight){
                    TreeNode node = queue.poll();
                    singleLevelList.add(node.val);
                    if (node.left != null) {
                        queue.add(node.left);
                    }
                    if (node.right != null) {
                        queue.add(node.right);
                    }
                }
                else {
                    TreeNode node = queue.removeLast();
                    singleLevelList.add(node.val);
                    if (node.right != null) {
                        queue.addFirst(node.right);
                    }
                    if (node.left != null) {
                        queue.addFirst(node.left);
                    }
                }
            }
            finalList.add(singleLevelList);
            lefttoRight = !lefttoRight;
        }

        return finalList;
    }
    //https://leetcode.com/problems/average-of-levels-in-binary-tree/description/
    public List<Double> averageOfLevels(TreeNode root){
        List<Double> finalList = new ArrayList<>();
        if (root == null) {
            return finalList;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int queueSize = queue.size();
            Double singleLevelList = 0.0;
            for (int i = 0; i < queueSize; i++) {
                TreeNode node = queue.poll();
                singleLevelList+=node.val;
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            singleLevelList=singleLevelList/queueSize;
            finalList.add(singleLevelList);
        }

        return finalList;
    }

    //Find successor of an element in binary tree.
    public TreeNode findSuccessor(TreeNode root, int keys){
        if (root == null) {
            return null;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node.left != null) {
                queue.add(node.left);
            }
            if (node.right != null) {
                queue.add(node.right);
            }
            if (node.val==keys){
                break;
            }
        }
        return queue.peek();
    }
    public List<List<Integer>> levelOrder(TreeNode root){

        List<List<Integer>> finalList=new ArrayList<>();
        if (root == null) {
            return finalList;
        }
        Queue<TreeNode> queue=new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()){
            int queueSize= queue.size();
            List<Integer> currentList=new ArrayList<>();
            for (int i=0;i<queueSize;i++){
                TreeNode node=queue.poll();
                currentList.add(node.val);
                if (node.left!=null){
                    queue.add(node.left);
                }
                if (node.right!=null){
                    queue.add(node.right);
                }
            }
            finalList.add(currentList);
        }
        return finalList;
    }


    //https://leetcode.com/problems/binary-tree-level-order-traversal-ii/
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> finalList=new ArrayList<>();
        Queue<TreeNode> queue=new LinkedList<>();
        if(root==null){
            return finalList;
        }
        queue.add(root);
        while (!queue.isEmpty()){
            int queueSize= queue.size();
            List<Integer> currentList=new ArrayList<>();
            for (int i=0;i<queueSize;i++){
                TreeNode node=queue.poll();
                currentList.add(node.val);
                if (node.left!=null){
                    queue.add(node.left);
                }
                if (node.right!=null){
                    queue.add(node.right);
                }
            }
            finalList.add(0,currentList);
        }
        return finalList;
    }


    //https://leetcode.com/problems/populating-next-right-pointers-in-each-node/description/
    public Node1 connect(Node1 root) {
        // Base case: If the tree is empty, there is nothing to connect
        if (root == null) {
            return root;
        }

        // Start with the root node. 'leftMost' keeps track of the
        // first node of the current level we are processing.
        Node1 leftMost = root;

        // Loop through the levels. Since it's a perfect binary tree,
        // if leftMost.left is null, we have reached the leaf nodes (bottom level).
        while (leftMost.left != null) {

            // 'current' traverses the nodes horizontally across the current level
            Node1 current = leftMost;

            // Traverse all nodes at the current level from left to right
            while (current != null) {

                // Connection 1: Connect the left child to the right child of the same parent
                // Example: Connect node 2's left child (4) to node 2's right child (5)
                current.left.next = current.right;

                // Connection 2: Connect the right child to the left child of the NEXT parent
                // We can only do this if a next parent exists at this level
                // Example: Connect node 2's right child (5) to node 3's left child (6)
                if (current.next != null) {
                    current.right.next = current.next.left;
                }

                // Move horizontally to the next node on the same level
                current = current.next;
            }

            // Move down to the first node of the next level
            leftMost = leftMost.left;
        }

        // Return the root of the modified tree
        return root;
    }

    //https://leetcode.com/problems/binary-tree-right-side-view/description/
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> finalList=new ArrayList<>();
        if (root == null) {
            return finalList;
        }
        Queue<TreeNode> queue=new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()){
            int queueSize= queue.size();
            int currentList=0;
            for (int i=0;i<queueSize;i++){
                TreeNode node=queue.poll();
                currentList=node.val;
                if (node.left!=null){
                    queue.add(node.left);
                }
                if (node.right!=null){
                    queue.add(node.right);
                }
            }
            finalList.add(currentList);
        }
        return finalList;
    }
    public class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
    }

    //This node is by leetcode
    class Node1 {
        public int val;
        public Node1 left;
        public Node1 right;
        public Node1 next;

        public Node1() {}

        public Node1(int _val) {
            val = _val;
        }

        public Node1(int _val, Node1 _left, Node1 _right, Node1 _next) {
            val = _val;
            left = _left;
            right = _right;
            next = _next;
        }
    };

    //https://leetcode.com/problems/cousins-in-binary-tree/description/
    public boolean isCousins(TreeNode root, int x, int y) {
        TreeNode xx=findNode(root,x);
        TreeNode yy=findNode(root,y);
        return (level(root,xx,0) == level(root,yy,0) && (!isSibling(root,xx,yy)));
    }

    private boolean isSibling(TreeNode node, TreeNode xx, TreeNode yy) {
        if (node==null){
            return false;
        }
        return ((node.left==xx&&node.right==yy)||(node.left==yy&&node.right==xx)||isSibling(node.left,xx,yy)||isSibling(node.right, xx, yy));
    }

    private int level(TreeNode node, TreeNode target, int height) {
        if (node==null){
            return 0;
        }
        if (node.val== target.val){
            return height;
        }
        int left=level(node.left,target,height+1);
        if (left!=0){
            return left;
        }
        return level(node.right,target,height+1);

    }

    private TreeNode findNode(TreeNode node, int num) {
        if (node==null){
            return null;
        }
        if (node.val==num){
            return node;
        }
        TreeNode n=findNode(node.left,num);
        if (n!=null){
            return n;
        }
        return findNode(node.right,num);
    }


    //https://leetcode.com/problems/symmetric-tree/description/
    public boolean isSymmetric(TreeNode node) {
        // Edge case: An empty tree is technically symmetric
        if (node == null) {
            return true;
        }

        // Use a queue to perform a Breadth-First Search (BFS) / Level-order traversal
        Queue<TreeNode> queue = new LinkedList<>();

        // Introduce the left and right subtrees to be compared
        queue.add(node.left);
        queue.add(node.right);

        while (!queue.isEmpty()) {
            // Pull the next pair of nodes to compare
            TreeNode left = queue.poll();
            TreeNode right = queue.poll();

            // If both nodes are null, they match symmetrically; move to the next pair
            if (left == null && right == null) {
                continue;
            }

            // If only one of the nodes is null, the tree is asymmetric
            if (left == null || right == null) {
                return false;
            }

            // If the values don't match, it's not symmetric
            if (left.val != right.val) {
                return false;
            }

            // Add the next level of child nodes in "mirror order":
            // 1. Outside nodes: left child of left, and right child of right
            queue.add(left.left);
            queue.add(right.right);

            // 2. Inside nodes: right child of left, and left child of right
            queue.add(left.right);
            queue.add(right.left);
        }

        // If the queue empties without finding any mismatches, the tree is symmetric 🎉
        return true;
    }

}
