package StackQueues;
//https://leetcode.com/problems/design-a-stack-with-increment-operation/submissions/2123770565/
class customStackSum {
    int index = 0;
    int[] arr;
    public customStackSum(int maxSize) {
        arr = new int[maxSize];
    }

    public void push(int x) {
        if (index >= arr.length){
            return;
        }
        arr[index] = x;
        index++;
    }

    public int pop() {
        if (index == 0){
            return -1;
        }
        else {
            index--;
            int temp = arr[index];
            arr[index] = 0;
            return temp;
        }
    }

    public void increment(int k, int val) {
        if(arr.length < k){
            for(int i = 0; i < arr.length; i++){
                arr[i] += val;
            }
        }
        else {
            for(int i = 0; i < k; i++){
                arr[i] += val;
            }
        }
    }

    public static void main(String[] args) {
        customStackSum stk = new customStackSum(3);
        stk.push(1);
        stk.push(2);
        System.out.println(stk.pop());
        stk.push(2);                          // stack becomes [1, 2]
        stk.push(3);                          // stack becomes [1, 2, 3]
        stk.push(4);
        stk.increment(5, 100);                // stack becomes [101, 102, 103]
        stk.increment(2, 100);
        stk.pop();
        stk.pop();
        stk.pop();
        stk.pop();
    }
}
