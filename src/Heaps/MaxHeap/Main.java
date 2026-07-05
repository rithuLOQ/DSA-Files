package Heaps.MaxHeap;

import LinkedList.Questions.InterviewQns;

public class Main {
    public static void main(String[] args) {
        MaxHeap<Integer> heap=new MaxHeap<>();
        int[] num={16,14,10,8,7,9,3,2,4};
        for (int i = 0; i < num.length; i++) {
            heap.insert(num[i]);
        }

        heap.display();

        System.out.println("Removed Item: " + heap.remove());
        heap.display();

        heap.heapSort();

        Integer[] arr={4,1,3,2,16,9,10,14,8,7};
        heap.heapify(arr);

        heap.display();
    }
}
