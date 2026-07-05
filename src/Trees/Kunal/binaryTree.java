package Trees.Kunal;

import Search.LinearSearch;
import com.sun.source.tree.BreakTree;
import com.sun.source.tree.Tree;

import java.lang.ref.SoftReference;
import java.util.*;

public class binaryTree {
    public binaryTree() {
    }

    public class Node{
        Node left;
        Node right;
        int val;
        public Node(int val){
            this.val=val;
        }
    }
    protected Node root;
    /**
     * Public method to initiate the creation of the binary tree.
     * It takes user input for the root node and then triggers the recursive population.
     * * @param scanner The Scanner object passed from the main method to read user inputs.
     */
    public void populate(Scanner scanner) {
        System.out.println("Enter the root value: ");
        int value = scanner.nextInt();

        // Create the very first node of the tree (the root) 🔑
        root = new Node(value);

        // Call the private helper method to recursively build the rest of the tree starting from the root
        populate(scanner, root);
    }

    /**
     * Private helper method that recursively asks the user whether to insert left or right nodes.
     * This builds the tree in a Pre-order fashion (Root -> Left -> Right). 🌿
     * * @param scanner The Scanner object to read user decisions and values.
     * @param node The current node we are trying to attach children to.
     */
    private void populate(Scanner scanner, Node node) {
        // --- STEP 1: Handle the Left Child ---
        System.out.println("Do you want to insert an item to the left of : " + node.val);
        boolean left = scanner.nextBoolean();

        if (left) {
            System.out.println("Enter the value that need to be added to the left of : " + node.val);
            int value = scanner.nextInt();

            // Link the new node to the left of the current node
            node.left = new Node(value);

            // Recursively move deeper into the left subtree ↙️
            populate(scanner, node.left);
        }

        // --- STEP 2: Handle the Right Child ---
        System.out.println("Do you want to insert an item to the right of : " + node.val);
        boolean right = scanner.nextBoolean();

        if (right) {
            System.out.println("Enter the value that need to be added to the right of : " + node.val);
            int value = scanner.nextInt();

            // Link the new node to the right of the current node
            node.right = new Node(value);

            // Recursively move deeper into the right subtree ↘️
            populate(scanner, node.right);
        }
    }

    /**
     * Public method to print the tree elements.
     * Acts as a wrapper to kickstart the recursive display from the root node.
     */
    public void display() {
        display(root);
    }

    /**
     * Private helper method to print the tree using Pre-order Traversal (Node -> Left -> Right). 🪵
     * It prints the current node value first, then visits the entire left subtree, then the right subtree.
     * * @param node The current node being visited.
     */
    private void display(Node node) {
        // Base Case: If the current node is null (empty branch), stop the recursion 🛑
        if (node == null) {
            return;
        }

        // 1. Process/Print the current node's value
        System.out.println(node.val);

        // 2. Recurse down the left child
        display(node.left);

        // 3. Recurse down the right child
        display(node.right);
    }

    /**
     * Public method to print the tree in a visually structured, readable format.
     * It initiates the pretty print starting at the root at level 0. 🎨
     */
    public void prettyDisplay() {
        prettyDisplay(root, 0);
    }

    /**
     * Private helper method that prints the tree horizontally (rotated 90 degrees counter-clockwise).
     * It uses a modified Reverse In-order Traversal (Right -> Node -> Left) so that higher values/right branches
     * appear at the top of the console output.
     * * @param node The current node being processed.
     * @param level The current depth/level in the tree, used to calculate indentation.
     */
    private void prettyDisplay(Node node, int level) {
        // Base Case: If the node doesn't exist, turn back 🛑
        if (node == null) {
            return;
        }

        // 1. Visit the Right Subtree first (so it prints at the top of the screen) ⬆️
        prettyDisplay(node.right, level + 1);

        // 2. Print the current node with appropriate indentation 📝
        if (level != 0) {
            // Print the vertical lines '|' for each level leading up to the current node
            // (level - 1) times to leave room for the arrow
            for (int i = 0; i < level - 1; i++) {
                System.out.print("|\t\t");
            }
            // Print the final connector arrow and the node value
            System.out.println("|---> " + node.val);
        } else {
            // If it's the root node (level 0), print it directly without any indentation or arrows
            System.out.println(node.val);
        }

        // 3. Visit the Left Subtree last (so it prints at the bottom of the screen) ⬇️
        prettyDisplay(node.left, level + 1);
    }
    public void preOrder(){
        preOrder(root);
    }
    private void preOrder(Node node){
        if (node==null){
            return;
        }
        System.out.println(node.val+" -> ");
        preOrder(node.left);
        preOrder(node.right);
    }


    //https://leetcode.com/problems/diameter-of-binary-tree/description/
    int diameter=0;
    public int diameterOfBinaryTree(TreeNode root) {
        heightInthisPrblm(root);
        return diameter-1;
    }
    private int heightInthisPrblm(TreeNode node){
        if (node==null){
            return 0;
        }
        int left=heightInthisPrblm(node.left);
        int right=heightInthisPrblm(node.right);
        int tempDiameter=left+right+1;
        Math.max(tempDiameter,diameter);
        return Math.max(left,right)+1;
    }


    //https://leetcode.com/problems/invert-binary-tree/description/
    public TreeNode invertTree(TreeNode node) {
        if(node==null){
            return node;
        }
        TreeNode tempNode=node.right;
        node.right=node.left;
        node.left=tempNode;
        invertTree(node.left);
        invertTree(node.right);
        return node;
    }
    public TreeNode invertTreeKunal(TreeNode node){
        if (node==null){
            return node;
        }
        TreeNode left=invertTreeKunal(node.left);
        TreeNode right=invertTreeKunal(node.right);
        node.left=right;
        node.right=left;
        return node;
    }

    //https://leetcode.com/problems/maximum-depth-of-binary-tree/description/
    public int maxDepth(TreeNode root) {
        return height(root);
    }
    private int height(TreeNode node){
        if (node==null){
            return 0;
        }
        int left=height(node.left);
        int right=height(node.right);
        return Math.max(left,right)+1;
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

  //https://leetcode.com/problems/flatten-binary-tree-to-linked-list/
  public void flatten(TreeNode root) {
        TreeNode node=root;
        while (node!=null){
            if (node.left!=null){
                TreeNode current=node.left;
                while (current.right!=null){
                    current=current.right;
                }
                current.right=node.right;
                node.right=node.left;
                node.left=null;
            }
            node=node.right;
        }
  }
//https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/description/
  public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root==null){
            return null;
        }
        if (root==p || root == q){
            return root;
        }
        TreeNode left=lowestCommonAncestor(root.left,p,q);
        TreeNode right=lowestCommonAncestor(root.right,p,q);
        if (left!=null && right!=null){
            return root;
        }
        return left==null?right:left;
  }

    //https://leetcode.com/problems/kth-smallest-element-in-a-bst/
    int count=0;
    public int kthSmallest(TreeNode root, int k) {
       return helper(root,k).val;
    }

    private TreeNode helper(TreeNode node, int k) {
        if (node==null){
            return null;
        }
        TreeNode left=helper(node.left,k);
        if(left!=null){
            return left;
        }
        count++;
        if (count==k){
            return node;
        }
        return helper(node.right,k);
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder.length==0||inorder.length==0){
            return null;
        }
        int root=preorder[0];
        int indexOfRoot=0;
        for (int i=0;i<inorder.length;i++){
            if (inorder[i]==root){
                indexOfRoot=i;
            }
        }
        TreeNode node=new TreeNode(root);
        node.left=buildTree(Arrays.copyOfRange(preorder,1,indexOfRoot+1),Arrays.copyOfRange(inorder,0,indexOfRoot));
        node.right=buildTree(Arrays.copyOfRange(preorder,indexOfRoot+1,preorder.length),Arrays.copyOfRange(inorder,indexOfRoot+1,inorder.length));
        return node;
    }

    //https://leetcode.com/problems/serialize-and-deserialize-binary-tree/description/
    // Encodes a tree to a single string.
    public String serialize(TreeNode root){
        StringBuffer tree=new StringBuffer();
        serializeHelper(root,tree);
        return tree.toString();
    }
    void serializeHelper(TreeNode node,StringBuffer list){
        if (node==null){
            list.append("null,");
            return;
        }
        list.append(Integer.toString(node.val)).append(",");
        serializeHelper(node.left,list);
        serializeHelper(node.right,list);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String tree) {
        if (tree.isEmpty()) return null;
        List<String> list=new ArrayList<>(Arrays.asList(tree.split(",")));
        Collections.reverse(list);
        return deserializeHelper(list);
    }
    private TreeNode deserializeHelper(List<String> list){
        String val=list.remove(list.size()-1);
        if (val.charAt(0)=='n'){
            return null;
        }
        TreeNode node=new TreeNode(Integer.parseInt(val));
        node.left=deserializeHelper(list);
        node.right=deserializeHelper(list);
        return node;
    }


    //https://leetcode.com/problems/path-sum/description/
    public boolean hasPathSum(TreeNode node, int targetSum) {
        if (node == null) {
            return false;
        }
        if (node.left == null && node.right == null) {
            return targetSum == node.val;
        }
        boolean left=hasPathSum(node.left,targetSum-node.val);
        if (left){
            return true;
        }
        return hasPathSum(node.right,targetSum-node.val);
    }


    //https://leetcode.com/problems/sum-root-to-leaf-numbers/description/
    int total=0;
    public int sumNumbers(TreeNode node) {
        if (node==null){
            return 0;
        }
        total=0;
        helperSumNumbers(node,0);
        return total;
    }
    private void helperSumNumbers(TreeNode node,int count){
        if (node==null){
            return;
        }
        if (node.left==null&&node.right==null){
            count=(count*10)+node.val;
            total+=count;
        }
        count=(count*10)+node.val;
        helperSumNumbers(node.left,count);
        helperSumNumbers(node.right,count);
    }

    //Kunal Approach
    public int sumNumbersKunal(TreeNode root) {
        return helperKunal(root, 0);
    }
    int helperKunal(TreeNode node, int sum) {
        if(node == null) {
            return 0;
        }
        sum = sum * 10 + node.val;
        if (node.left == null && node.right == null) {
            return sum;
        }
        return helperKunal(node.left, sum) + helperKunal(node.right, sum);
    }


    //https://leetcode.com/problems/binary-tree-maximum-path-sum/
    int maxPathSum=0;
    public int maxPathSum(TreeNode root) {
        if (root==null){
            return 0;
        }
        maxPathSum=0;
        helperMaxPathSum(root);
        return maxPathSum;
    }

    private int helperMaxPathSum(TreeNode node) {
        if (node==null){
            return 0;
        }
        int left=helperMaxPathSum(node.left);
        int right=helperMaxPathSum(node.right);
        left=Math.max(0,left);
        right=Math.max(0,right);
        maxPathSum=Math.max(maxPathSum,(left+right+node.val));
        return Math.max(left,right)+node.val;
    }

    //https://leetcode.com/problems/same-tree/description/?envType=problem-list-v2&envId=binary-tree
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p==null && q==null){
            return true;
        }
        if(p==null || q==null || p.val!=q.val ){
            return false;
        }
        return isSameTree(p.left,q.left) && isSameTree(p.right,q.right);
    }

    //https://leetcode.com/problems/convert-sorted-list-to-binary-search-tree/?envType=problem-list-v2&envId=binary-tree
    public TreeNode sortedListToBST(ListNode head) {
        if (head==null) return null;
        if (head.next==null) return new TreeNode(head.val);
        ListNode fast=head;
        ListNode slow=head;
        ListNode prev=head;
        while (fast!=null && fast.next!=null){
            prev=slow;
            fast=fast.next.next;
            slow=slow.next;
        }
        if (prev!=null){
            prev.next=null;
        }
        TreeNode root=new TreeNode(slow.val);
        if (head!=slow){
            root.left=sortedListToBST(head);
        }
        if (slow.next!=null){
            root.right=sortedListToBST(slow.next);
        }
        return root;
    }
    public class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }

    //https://leetcode.com/problems/delete-node-in-a-bst/?envType=problem-list-v2&envId=binary-tree
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root.val>key){
            root.left=leftSearch(root,key);
        }
        else {
            //rightSearch(root,key);
        }
        return new TreeNode();
    }
    private TreeNode leftSearch(TreeNode node,int key){
        TreeNode removable=findNode(node.left,key);
        if (removable.right==null){
            return removable.left;
        }
        else {
            TreeNode current=removable.right;
            TreeNode temp=current;
            while (temp.left!=null){
                temp=temp.left;
            }
            temp.left=removable.left;
            removable.left=null;
            removable.right=null;
            return current;
        }
    }
    private TreeNode findNode(TreeNode node,int key){
        if (node==null){
            return null;
        }
        if (node.val==key){
            return node;
        }
        TreeNode left=findNode(node.left,key);
        if (left!=null) {
            return left;
        }
        return findNode(node.right,key);
    }

    public TreeNode buildTreeIP(int[] inorder, int[] postorder) {
        if (inorder.length==0||postorder.length==0){
            return null;
        }
        int center=postorder[postorder.length-1];
        int index=0;
        for (int i = 0; i < inorder.length; i++) {
            if (inorder[i]==center){
                index=i;
                break;
            }
        }
        TreeNode node=new TreeNode(center);
        node.left=buildTreeIP(
                Arrays.copyOfRange(inorder,0,index),
                Arrays.copyOfRange(postorder,0,index
                ));
        node.right=buildTreeIP(
                Arrays.copyOfRange(inorder,index+1,inorder.length),
                Arrays.copyOfRange(postorder,index,postorder.length-1
                ));
        return node;
    }

    //https://leetcode.com/problems/validate-binary-search-tree/?envType=problem-list-v2&envId=binary-tree
    public boolean isValidBST(TreeNode root) {
        //set range of the values initially long's minimum value to maximum. as we traverse in tree the range decreses.
        return helperIsValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    private boolean helperIsValidBST(TreeNode node,long min,long max){
        if (node==null){
            return true;
        }

        //if the value is out of the range then it will return false
        if (node.val <= min || node.val >= max){
            return false;
        }

        //here it is AND because both left and right should be correct
        return helperIsValidBST(node.left, min, node.val) && helperIsValidBST(node.right,node.val,max);
    }


    //https://leetcode.com/problems/count-complete-tree-nodes/description/?envType=problem-list-v2&envId=binary-tree
    public int countNodes(TreeNode root) {
        return helperCountNodes(root,0);
    }
    public int helperCountNodes(TreeNode node ,int count){
        if (node==null){
            return 0;
        }
        int left=helperCountNodes(node.left,count);
        int right=helperCountNodes(node.right,count);
        count=left+right+1;
        return count;
    }

    //https://leetcode.com/problems/binary-tree-paths/?envType=problem-list-v2&envId=binary-tree
    ArrayList<ArrayList<Integer>> AllPaths=new ArrayList<>();
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> finalList=new ArrayList<>();
        helperbinaryTreePaths(root, new ArrayList<>());
        for (ArrayList<Integer> list:AllPaths){
            StringBuffer temp=new StringBuffer();
            for (int i = 0; i < list.size(); i++) {
                temp.append(list.get(i));
                if (i < list.size() - 1) {
                    temp.append("->");
                }
            }
            finalList.add(temp.toString());
        }
        return finalList;
    }
    public void helperbinaryTreePaths(TreeNode node, ArrayList<Integer> pathList){
        if (node==null){
            return;
        }
        pathList.add(node.val);
        if (node.left==null && node.right==null){
            AllPaths.add(new ArrayList<>(pathList));
        }
        helperbinaryTreePaths(node.left,pathList);
        helperbinaryTreePaths(node.right,pathList);
        pathList.remove(pathList.size() - 1);
    }


    //https://leetcode.com/problems/sum-of-left-leaves/description/?envType=problem-list-v2&envId=binary-tree
    int a=0;
    public int sumOfLeftLeaves(TreeNode root) {
        if (root==null){
            return 0;
        }
        if (root.left!=null && root.left.left==null && root.left.right==null){
            a+=root.left.val;
        }
        a+=sumOfLeftLeaves(root.left);
        a+=sumOfLeftLeaves(root.right);
        return a;
    }

    //https://leetcode.com/problems/find-mode-in-binary-search-tree/?envType=problem-list-v2&envId=binary-tree

    //https://leetcode.com/problems/convert-bst-to-greater-tree/?envType=problem-list-v2&envId=binary-tree
    //Exam Days
    //https://leetcode.com/problems/binary-search-tree-to-greater-sum-tree/description/?envType=problem-list-v2&envId=binary-tree
    int sum=0;
    public TreeNode convertBST(TreeNode node) {
        if (node==null){
            return null;
        }
        convertBST(node.right);
        int temp=node.val;
        node.val=node.val+sum;
        sum=sum+temp;
        convertBST(node.left);
        return node;
    }

    //https://leetcode.com/problems/path-sum-ii/description/?envType=problem-list-v2&envId=binary-tree
    List<List<Integer>> mainList=new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        helperPathSum(root, targetSum, new ArrayList<>());
        return mainList;
    }

    public void helperPathSum(TreeNode node, int targetSum, List<Integer> list){
        if (node==null){
            return;
        }
        list.add(node.val);
        if (node.left==null&&node.right==null&&targetSum-node.val==0){
            mainList.add(new ArrayList<>(list));
        }
        helperPathSum(node.left,targetSum-node.val,list);
        helperPathSum(node.right,targetSum-node.val,list);
        list.remove(list.size()-1);
    }



    //https://leetcode.com/problems/find-bottom-left-tree-value/?envType=problem-list-v2&envId=binary-tree
    public int findBottomLeftValue(TreeNode node) {
        if (node==null){
            return 0;
        }
        if(node.left==null && node.right==null){
            return node.val;
        }
        if (height(node.left)>=height(node.right)){
            return findBottomLeftValue(node.left);
        }
        else {
            return findBottomLeftValue(node.right);
        }
    }


    public int findBottomLeftValue1(TreeNode node){
        Queue<TreeNode> queue=new LinkedList<>();
        queue.add(node);
        TreeNode current=null;
        while (!queue.isEmpty()){
            current=queue.poll();
            if (current.right!=null){
                queue.add(current.right);
            }
            if (current.left!=null){
                queue.add(current.left);
            }
        }
        return current.val;
    }


    //https://leetcode.com/problems/minimum-absolute-difference-in-bst/?envType=problem-list-v2&envId=binary-tree
    int diff=Integer.MAX_VALUE;
    TreeNode prev=null;
    public int getMinimumDifference(TreeNode node) {
        inorder(node);
        return diff;
    }
    private void inorder(TreeNode node){
        if(node==null){
            return;
        }
        inorder(node.left);
        if (prev!=null){
            diff=Math.min(diff, Math.abs(node.val-prev.val));
        }
        prev=node;
        inorder(node.right);
    }


    //https://leetcode.com/problems/find-largest-value-in-each-tree-row/?envType=problem-list-v2&envId=binary-tree
    public List<Integer> largestValues(TreeNode root) {
        if (root==null){
            return null;
        }
        List<Integer> list=new ArrayList<>();
        Queue<TreeNode> queue=new LinkedList<>();
        queue.add(root);
        list.add(root.val);
        while(!queue.isEmpty()){
            int queueSize= queue.size();
            int maxQueue=Integer.MIN_VALUE;
            for (int i = 0; i < queueSize; i++) {
                TreeNode temp=queue.poll();
                if (maxQueue<temp.val){
                    maxQueue=temp.val;
                }
                if (temp.left!=null)queue.add(temp.left);
                if (temp.right!=null)queue.add(temp.right);
            }
            list.add(maxQueue);
        }
        return list;

    }
}

//Sample Output
//Enter the root value:
//        1
//Do you want to insert an item to the left of : 1
//        true
//Enter the value that need to be added to the left of : 1
//        2
//Do you want to insert an item to the left of : 2
//        true
//Enter the value that need to be added to the left of : 2
//        4
//Do you want to insert an item to the left of : 4
//        false
//Do you want to insert an item to the right of : 4
//        false
//Do you want to insert an item to the right of : 2
//        true
//Enter the value that need to be added to the right of : 2
//        5
//Do you want to insert an item to the left of : 5
//        false
//Do you want to insert an item to the right of : 5
//        false
//Do you want to insert an item to the right of : 1
//        true
//Enter the value that need to be added to the right of : 1
//        3
//Do you want to insert an item to the left of : 3
//        true
//Enter the value that need to be added to the left of : 3
//        6
//Do you want to insert an item to the left of : 6
//        false
//Do you want to insert an item to the right of : 6
//        false
//Do you want to insert an item to the right of : 3
//        true
//Enter the value that need to be added to the right of : 3
//        7
//Do you want to insert an item to the left of : 7
//        false
//Do you want to insert an item to the right of : 7
//        false
//        |		|---> 7
//        |---> 3
//        |		|---> 6
//        1
//        |		|---> 5
//        |---> 2
//        |		|---> 4
