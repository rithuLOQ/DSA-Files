package Heaps.MaxHeap;

import java.util.ArrayList;

public class MaxHeap<T extends Comparable<T>> {
    private ArrayList<T> list;

    public MaxHeap() {
        list=new ArrayList<>();
    }

    private int parent(int index){
        return (index-1)/2;
    }
    private int left(int index){
        return (index*2)+1;
    }
    private int right(int index){
        return (index*2)+2;
    }

    private void swap(int first, int second){
        T temp=list.get(first);
        list.set(first,list.get(second));
        list.set(second,temp);
    }

    public void insert(T val){
        list.add(val);
        upShift(list.size()-1);
    }
    private void upShift(int index) {
        if (index==0){
            return;
        }
        int parent=parent(index);
        if ((list.get(index).compareTo(list.get(parent)))>0){
            swap(index,parent);
            upShift(parent);
        }
    }

    public T remove(){
        if (list.isEmpty()){
            return null;
        }
        T temp=list.get(0);
        T last=list.remove(list.size()-1);
        if (!list.isEmpty()){
            list.set(0,last);
            downShift(0);
        }
        return temp;
    }
    private void downShift(int index){
        int left=left(index);
        int right=right(index);
        int max=index;
        if (left<list.size() && (list.get(max).compareTo(list.get(left)))<0){
            max=left;
        }
        if (right<list.size() && (list.get(max).compareTo(list.get(right)))<0){
            max=right;
        }
        if (max!=index){
            swap(max,index);
            downShift(max);
        }
    }

    public void display(){
        System.out.println(list);
    }

    public void heapSort(){
        ArrayList<T> heapList=new ArrayList<>();
        while (!list.isEmpty()){
            heapList.add(this.remove());
        }
        System.out.println(heapList);
    }

    public void heapify(T[] arr) {
        list = new ArrayList<>();

        for (T item : arr) {
            list.add(item);
        }

        for (int i = parent(list.size() - 1); i >= 0; i--) {
            downShift(i);
        }
    }

}
