package StackQueues;

public class dynamicStack extends customStack{
    public dynamicStack() {
        super(); // it will call CustomStack()
    }

    public dynamicStack(int size) {
        super(size); // it will call CustomStack(int size)
    }
    @Override
    public boolean push(int num){
        if (super.isFull()){
            int[] temp=new int[arr.length*2];
            for (int j = 0; j < arr.length; j++) {
                temp[j]=arr[j];
            }
            arr=temp;
        }
        return super.push(num);
    }
}
