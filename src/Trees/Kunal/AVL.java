package Trees.Kunal;
//https://claude.ai/share/d3f54d55-8c73-4086-b99e-f4fc67a44be7
/**
 * ============================================================
 *  AVL TREE — Self-Balancing Binary Search Tree
 * ============================================================
 *
 *  WHAT IS AN AVL TREE?
 *  - A BST (Binary Search Tree) where the HEIGHT DIFFERENCE
 *    between the left and right subtrees of ANY node is at
 *    most 1. This difference is called the "Balance Factor".
 *
 *  WHY AVL OVER PLAIN BST?
 *  - A plain BST degenerates into a linked list if you insert
 *    sorted data (e.g., 1, 2, 3, 4...) → O(n) operations.
 *  - AVL auto-balances via ROTATIONS → guarantees O(log n)
 *    insert, delete, and search always.
 *
 *  BALANCE FACTOR = height(left) - height(right)
 *  Valid values: -1, 0, +1
 *  If BF > 1  → Left Heavy  → rotate right
 *  If BF < -1 → Right Heavy → rotate left
 *
 *  4 ROTATION CASES:
 *  ┌──────────────────────────────────────────────────────┐
 *  │  Case         │ Trigger         │ Fix                │
 *  ├──────────────────────────────────────────────────────┤
 *  │ Left-Left     │ BF > 1 & left   │ Right Rotate       │
 *  │               │ child BF >= 0   │                    │
 *  │ Left-Right    │ BF > 1 & left   │ Left Rotate child  │
 *  │               │ child BF < 0    │ → Right Rotate     │
 *  │ Right-Right   │ BF < -1 & right │ Left Rotate        │
 *  │               │ child BF <= 0   │                    │
 *  │ Right-Left    │ BF < -1 & right │ Right Rotate child │
 *  │               │ child BF > 0    │ → Left Rotate      │
 *  └──────────────────────────────────────────────────────┘
 */
public class AVL {

    public AVL() {
        // Constructor — nothing to initialize because root starts as null by default
    }

    // ──────────────────────────────────────────────────────────────
    //  INNER CLASS: NODE
    //  Each node stores a value, links to left/right children,
    //  and its own HEIGHT (used to compute balance factor).
    //  Height of a leaf node = 0. Height of null = -1 (by convention).
    // ──────────────────────────────────────────────────────────────
    private class Node {
        Node left;    // Left child (holds values LESS than this node)
        Node right;   // Right child (holds values GREATER than this node)
        int height;   // Height of this node in the tree (leaf = 0)
        int val;      // The actual value stored in this node

        public Node(int val) {
            this.val = val;
            // left, right are null by default (no children yet)
            // height is 0 by default (new node is always a leaf)
        }
    }

    private Node root; // The topmost node of the tree (entry point)

    // ──────────────────────────────────────────────────────────────
    //  HEIGHT HELPERS
    //  Why a helper? Because node.height would throw NullPointerException
    //  if the node is null. This helper safely returns -1 for null nodes.
    //
    //  Convention: height(null) = -1, height(leaf) = 0
    //  This means: height(node) = max(height(left), height(right)) + 1
    // ──────────────────────────────────────────────────────────────
    public int height() {
        return height(root); // Public: returns height of the whole tree
    }

    private int height(Node node) {
        if (node == null) {
            return -1; // Null nodes have height -1 by AVL convention
        }
        return node.height; // Otherwise return the stored height value
    }

    // ──────────────────────────────────────────────────────────────
    //  EMPTY CHECK
    // ──────────────────────────────────────────────────────────────
    public boolean isEmpty() {
        return root == null;
    }

    // ──────────────────────────────────────────────────────────────
    //  INSERT — Public entry point
    //  The user calls this. It delegates to the private recursive helper.
    //  We reassign root because the root itself might change after rotation.
    // ──────────────────────────────────────────────────────────────
    public void insert(int val) {
        root = insert(val, root);
    }

    // ──────────────────────────────────────────────────────────────
    //  INSERT — Private recursive helper
    //
    //  HOW IT WORKS (think of it like a boomerang):
    //  1. Recurse DOWN the tree to find the correct null spot
    //  2. Create the new node there
    //  3. As recursion UNWINDS back up, update heights and rotate
    //
    //  Returns the node that should now occupy this position
    //  (may be different from the input node after a rotation)
    // ──────────────────────────────────────────────────────────────
    private Node insert(int val, Node node) {

        // BASE CASE: Found an empty spot → create and return the new node
        if (node == null) {
            node = new Node(val);
            return node;
        }

        // Go LEFT if value is smaller than current node
        if (val < node.val) {
            node.left = insert(val, node.left);
        }

        // Go RIGHT if value is larger than current node
        // (Duplicates are ignored — neither < nor > matches)
        if (val > node.val) {
            node.right = insert(val, node.right);
        }

        // UPDATE HEIGHT on the way back up (after recursion returns)
        // Formula: 1 + max(height of left child, height of right child)
        node.height = Math.max(height(node.left), height(node.right)) + 1;

        // CHECK BALANCE and rotate if needed
        // rotate() returns the new root of this subtree after any fix
        return rotate(node);
    }

    // ──────────────────────────────────────────────────────────────
    //  ROTATE — Decides WHICH rotation to apply (if any)
    //
    //  Balance Factor (BF) = height(left) - height(right)
    //  BF > 1  → Left heavy → need to rotate right (or left-right combo)
    //  BF < -1 → Right heavy → need to rotate left (or right-left combo)
    //
    //  4 CASES:
    //  1) Left-Left   (BF > 1 and left child's BF > 0)  → rightRotate
    //  2) Left-Right  (BF > 1 and left child's BF < 0)  → leftRotate child, then rightRotate
    //  3) Right-Right (BF < -1 and right child's BF < 0) → leftRotate
    //  4) Right-Left  (BF < -1 and right child's BF > 0) → rightRotate child, then leftRotate
    // ──────────────────────────────────────────────────────────────
    private Node rotate(Node node) {

        // ── LEFT HEAVY (more nodes on left side) ──
        if (height(node.left) - height(node.right) > 1) {

            // Left-Left Case: new node was inserted into LEFT child's LEFT subtree
            //      z                y
            //     / \             /   \
            //    y   T4   →      x     z
            //   / \             / \   / \
            //  x   T3          T1 T2 T3 T4
            if (height(node.left.left) - height(node.left.right) > 0) {
                return rightRotate(node);
            }

            // Left-Right Case: new node was inserted into LEFT child's RIGHT subtree
            //      z              z              x
            //     / \            / \           /   \
            //    y   T4  →      x   T4  →    y       z
            //   / \            / \           / \     / \
            //  T1   x         y  T3         T1 T2   T3 T4
            //      / \       / \
            //     T2  T3    T1  T2
            if (height(node.left.left) - height(node.left.right) < 0) {
                node.left = leftRotate(node.left); // Step 1: Left rotate the child
                return rightRotate(node);           // Step 2: Right rotate the root
            }
        }

        // ── RIGHT HEAVY (more nodes on right side) ──
        if (height(node.left) - height(node.right) < -1) {

            // Right-Right Case: new node was inserted into RIGHT child's RIGHT subtree
            //    z                  y
            //   / \               /   \
            //  T1   y     →      z     x
            //      / \          / \   / \
            //     T2   x       T1 T2 T3 T4
            if (height(node.right.left) - height(node.right.right) < 0) {
                return leftRotate(node);
            }

            // Right-Left Case: new node was inserted into RIGHT child's LEFT subtree
            //    z              z                 x
            //   / \            / \              /   \
            //  T1   y   →    T1   x    →       z     y
            //      / \           / \          / \   / \
            //     x  T4         T2   y       T1 T2 T3 T4
            //    / \                / \
            //   T2  T3             T3  T4
            if (height(node.right.left) - height(node.right.right) > 0) {
                node.right = rightRotate(node.right); // Step 1: Right rotate the child
                return leftRotate(node);              // Step 2: Left rotate the root
            }
        }

        // Tree is balanced — no rotation needed
        return node;
    }

    // ──────────────────────────────────────────────────────────────
    //  LEFT ROTATE
    //
    //  Used when tree is RIGHT heavy.
    //  'c' = the current unbalanced node (child in name convention)
    //  'p' = c's right child, which becomes the new root of this subtree
    //
    //  BEFORE:          AFTER:
    //    c                p
    //   / \             /   \
    //  T1   p    →     c     T3
    //      / \        / \
    //     T2  T3     T1  T2
    //
    //  T2 (p's original left child) becomes c's new right child.
    //  Heights are updated bottom-up (c first, then p).
    //
    //  ⚠️ BUG NOTE: There's a subtle bug here in the height update!
    //  It should be: Math.max(height(c.left), height(c.right)) + 1
    //  But currently it's: Math.max(height(c.left), height(c.right) + 1)
    //  The +1 is being added only to the right height, not after the max.
    //  → This can cause incorrect heights and break the balance checks!
    // ──────────────────────────────────────────────────────────────
    private Node leftRotate(Node c) {
        Node p = c.right;   // p will become the new root of this subtree
        Node t2 = p.left;   // T2 is p's left child that needs to be rehung

        c.right = t2;       // T2 becomes c's new right child
        p.left = c;         // c becomes p's new left child (p takes over)

        // Update c's height FIRST (c is now lower in the tree)
        c.height = Math.max(height(c.left), height(c.right))+1;

        // Update p's height AFTER (p is now higher, depends on c's new height)
        p.height = Math.max(height(p.left), height(p.right))+1;

        return p; // p is the new root of this subtree
    }

    // ──────────────────────────────────────────────────────────────
    //  RIGHT ROTATE
    //
    //  Used when tree is LEFT heavy.
    //  'p' = the current unbalanced node (parent in name convention)
    //  'c' = p's left child, which becomes the new root of this subtree
    //
    //  BEFORE:          AFTER:
    //      p               c
    //     / \            /   \
    //    c  T4    →     T1    p
    //   / \                  / \
    //  T1  T3               T3  T4
    //
    //  T3 (c's original right child) becomes p's new left child.
    //  Heights are updated bottom-up (p first, then c).
    //
    // ──────────────────────────────────────────────────────────────
    private Node rightRotate(Node p) {
        Node c = p.left;    // c will become the new root of this subtree
        Node t3 = c.right;  // T3 is c's right child that needs to be rehung

        c.right = p;        // p becomes c's right child (c takes over)
        p.left = t3;        // T3 becomes p's new left child

        // Update p's height FIRST (p is now lower in the tree)
        p.height = Math.max(height(p.left), height(p.right)) + 1;

        // Update c's height AFTER (c is now higher, depends on p's new height)
        c.height = Math.max(height(c.left), height(c.right)) + 1;

        return c; // c is the new root of this subtree
    }

    // ──────────────────────────────────────────────────────────────
    //  BALANCED CHECK
    //  Verifies the entire tree satisfies the AVL property.
    //  At every node: |height(left) - height(right)| <= 1
    //
    //  Uses recursion — both subtrees must also be balanced.
    //  O(n) time since every node is visited once.
    // ──────────────────────────────────────────────────────────────
    public boolean balanced() {
        return balanced(root);
    }

    private boolean balanced(Node node) {
        if (node == null) {
            return true; // An empty tree / leaf's null child is trivially balanced
        }
        // This node is balanced AND both subtrees must also be balanced
        return Math.abs(height(node.left) - height(node.right)) <= 1
                && balanced(node.left)
                && balanced(node.right);
    }

    // ──────────────────────────────────────────────────────────────
    //  DISPLAY — Pre-order traversal (Root → Left → Right)
    //  Prints each node along with a label describing its position.
    //  Good for debugging and visually verifying tree structure.
    // ──────────────────────────────────────────────────────────────
    public void display() {
        display(root, "Root Node: ");
    }

    private void display(Node node, String content) {
        if (node == null) {
            return; // Base case: nothing to print for null nodes
        }
        System.out.println(content + node.val);
        display(node.left, "Left child of " + node.val + " is ");
        display(node.right, "Right child of " + node.val + " is ");
    }

    // ──────────────────────────────────────────────────────────────
    //  POPULATE — Inserts all elements from an array one by one.
    //  Each insert triggers the AVL balancing logic automatically.
    //  Use this for arbitrary/random data.
    // ──────────────────────────────────────────────────────────────
    public void populate(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            insert(nums[i]);
        }
    }

    // ──────────────────────────────────────────────────────────────
    //  SELF BALANCE — Inserts a SORTED array in a balanced way.
    //
    //  WHY NEEDED? If you call populate() on a sorted array [1,2,3,4,5],
    //  even with AVL rotations, you might not get the most optimal shape.
    //  This method inserts the MIDDLE element first (like binary search),
    //  then recurses on left half and right half.
    //
    //  This guarantees a minimum-height tree for sorted input — similar
    //  to how "sorted array → BST" works in many interview problems.
    //
    //  Example for [1,2,3,4,5]:
    //  → Insert 3 (mid), then 1 (left mid), then 4 (right mid), etc.
    // ──────────────────────────────────────────────────────────────
    public void selfBalance(int[] arr) {
        selfBalance(arr, 0, arr.length);
    }

    private void selfBalance(int[] arr, int start, int end) {
        if (start >= end) {
            return; // Base case: no elements left in this segment
        }
        int mid = (start + end) / 2;
        insert(arr[mid]);              // Insert the middle element first
        selfBalance(arr, start, mid);  // Recurse on left half
        selfBalance(arr, mid + 1, end); // Recurse on right half
    }
}