package StackQueues;

class MinStack {
    private int[] arr;
    private int DEFAULT_SIZE=10;
    int i=0;
    int getMin=2147483647;
    public MinStack() {
        arr=new int[DEFAULT_SIZE];
    }
    protected boolean isFull() {
        return i==arr.length;
    }
    private boolean isEmpty() {
        return i==0;
    }
    public void push(int value) {
        if (isFull()){
            int[] temp=new int[arr.length*2];
            for (int j = 0; j < arr.length; j++) {
                temp[j]=arr[j];
            }
            arr=temp;
        }
        this.pushing(value);
        if (value<getMin){
            getMin=value;
        }
    }
    private void pushing(int num){
        if(isFull()){
            System.out.println("Stack is full!!");
        }
        else {
            arr[i]=num;
            i++;
        }
    }
    public void pop() {
        int removed=arr[i-1];
        i--;
        arr[i]=0;
    }

    public int top() {
        return arr[i-1];
    }

    public int getMin() {
        return getMin;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */
