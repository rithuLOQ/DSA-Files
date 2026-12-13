package sorting;

import java.util.Stack;

public class queueUsingStacks {
    class MyQueue<T extends Comparable<T>> {
        private Stack<T> mainQueue; //Main queue used for insertion operation
        private Stack<T> popQueue; //Used for pop and peek operation
        public MyQueue() {
            mainQueue=new Stack<>();
            popQueue=new Stack<>();
        }

        public void push(T x) {
            mainQueue.push(x);
        }

        public T pop() {
            peek();
            return popQueue.pop();
        }

        public T peek() {
            //Moves all the element from main queue to pop queue to get the first element.
            //It is not at all issue to empty the main queue because anyways the newly added elements are
            //added at the end of the queue. soo the elements in the pop queue should be emptied because those are first added (FIFO).
            //If the pop queue is emptied again the elements added in mainqueue will be added in pop queue
            if (popQueue.isEmpty()){
                while (!mainQueue.isEmpty()) {
                    popQueue.push(mainQueue.pop());
                }
            }
            return popQueue.peek();
        }

        public boolean empty() {
            return mainQueue.isEmpty();
        }
    }
}
