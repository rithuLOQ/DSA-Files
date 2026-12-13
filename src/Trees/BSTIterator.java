package Trees;
class BSTIterator {
    TreeNode root;
    public BSTIterator(TreeNode root) {
        this.root = root;
    }

//    public int next() {
//
//    }

    public boolean hasNext() {
        if (root.right!=null){
            return true;
        }
        return false;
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
}
