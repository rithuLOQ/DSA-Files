package Heaps;

import java.util.ArrayList;

public class Heap<T extends Comparable<T>> {
    private ArrayList<T> list;

    public Heap() {
        this.list = new ArrayList<>();
    }

    private void swap(int first,int second){
        T temp=list.get(first);
        list.set(first,list.get(second));
        list.set(second,temp);
    }
    private int parent(int index){
        return (index-1)/2;
    }
    private int left(int index){
        return index * 2 + 1;
    }
    private int right(int index){
        return index * 2 + 2;
    }

    public void insert(T val){
        list.add(val);
        upheap(list.size()-1);
    }
    private void upheap(int index){
        if (index==0){
            return;
        }
        int p=parent(index);
        if ((list.get(index).compareTo(list.get(p)))<0){
            swap(index,p);
            upheap(p);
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
            downheap(0);
        }
        return temp;
    }

    private void downheap(int index){
        int min=index;
        int left=left(index);
        int right=right(index);
        if (left<list.size() && (list.get(min).compareTo(list.get(left)))>0){
            min=left;
        }
        if (right<list.size() && (list.get(min).compareTo(list.get(right)))>0){
            min=right;
        }
        if (min!=index){
            swap(index,min);
            downheap(min);
        }
    }

    public void heapify(T[] arr){
        list=new ArrayList<>();
        for (T item:arr){
            list.add(item);
        }
        for (int i=parent(list.size()-1);i>=0;i--){
            downheap(i);
        }
    }

    public void display(){
        System.out.println(list);
    }
}
