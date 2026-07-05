package Heaps;

public class Main {
    public static void main(String[] args) {
        Heap<Integer> heap=new Heap<>();
        int[] nums={16,14,10,8,7,9,3,2,4,17};
        for (int i = 0; i < nums.length; i++) {
            heap.insert(nums[i]);
        }
        heap.display();
    }
}
