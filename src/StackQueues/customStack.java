package StackQueues;

public class customStack {
    protected int[] arr;
    private int DEFAULT_SIZE=10;
    int i=0;
    public customStack(){
        arr=new int[DEFAULT_SIZE];
    }

    public customStack(int size) {
        arr=new int[size];
    }

    public boolean push(int num){
        if(isFull()){
            System.out.println("Stack is full!!");
            return false;
        }
        else {
            arr[i]=num;
            i++;
        }
        return true;
    }

    protected boolean isFull() {
        return i==arr.length;
    }

    public int peek(){
        return arr[i-1];
    }
    public int pop(){
        int removed=arr[i-1];
        i--;
        arr[i]=0;
        return removed;
    }
    public void display(){
        if (isEmpty()){
            System.out.println("Stack is Empty");
        }
        for (int j = 0; j < i; j++) {
            System.out.print(arr[j] + " ");
        }
        System.out.println();
    }

    private boolean isEmpty() {
        return i==0;
    }

}
