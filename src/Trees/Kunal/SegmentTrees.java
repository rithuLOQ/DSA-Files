package Trees.Kunal;

public class SegmentTrees {
    public class Node{
        Node left;
        Node right;
        int startInterval;
        int endInterval;
        int val;

        public Node(int startInterval, int endInterval) {
            this.startInterval = startInterval;
            this.endInterval = endInterval;
        }
    }
    private Node root;

    public SegmentTrees(int[] arr) {
        this.root=construct(arr,0,arr.length-1);
    }
    public Node construct(int[] arr,int start,int end){
        if (start==end){
            Node leaf=new Node(start,end);
            leaf.val=arr[start];
            return leaf;
        }
        Node node=new Node(start,end);
        int mid = start + (end - start) / 2;
        node.left=construct(arr,start,mid);
        node.right=construct(arr,mid+1,end);
        node.val=node.left.val+node.right.val;
        return node;
    }
    public int query(int qsi,int qei){
        return this.query(this.root, qsi,qei);
    }

    private int query(Node node, int qsi, int qei) {
        //Case 1
        if (qsi > node.startInterval && qei < node.endInterval){
            return node.val;
        }
        //Case 2
        else if (qsi > node.endInterval || qei < node.startInterval){
            return 0;
        }
        //Case 3
        else {
            return query(node.left,qsi,qei) + query(node.right,qsi,qei);
        }
    }

    public void display(){
        display(root,"Root Node: ");
    }

    private void display(Node node, String content) {
        if (node==null){
            return;
        }
        System.out.println(content+node.val+" ["+ node.startInterval+","+node.endInterval+"]");
        display(node.left,"Left child of "+node.val+" is ");
        display(node.right,"Right child of "+node.val+" is ");
    }



}
