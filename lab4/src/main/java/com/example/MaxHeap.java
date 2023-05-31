package com.example;

public class MaxHeap<T extends Comparable<T>>{

    private T[] heap;
    private int position = -1;

    public MaxHeap(int capacity){
        heap = (T[]) new Comparable[capacity];
    }

    public T HEAP_EXTRACT_MAX() {
        if(isEmpty())return null;

        T result = heap[0];
        heap[0] = heap[position--];
        heap[position + 1] = null;
        fixDownward(position);

        return result;
    }

    public MaxHeap<T> MAX_HEAP_INSERT(T data) {
        if(isFull()) resize(2*heap.length);
        
        heap[++position] = data;
        fixUpward();
        
        return this;
    }

    // public void sort() {
    //     for(int i=0;i <= position;i++){
    //         swap(0,position - i);
    //         fixDownward(position - i - 1);
    //     }
    // }

    public T peek() {
        return heap[0];
    }

    public boolean isEmpty(){
        return position == 0;
    }

    public int size(){
        return position;
    }

    private boolean isFull(){
        return position == heap.length-1;
    }

    private void resize(int capacity){
        System.arraycopy(heap, 0,heap = (T[]) new Comparable[capacity],0,position+1);
    }

    private int getParent(int index){
        return (index-1)/2;
    }
    
    private int getLeftChild(int index){
        return 2 * index + 1;
    }
    
    private int getRightChild(int index){
        return 2 * index + 2;
    }

    private void fixUpward() {
        int index = position;
        int parentindex = getParent(index);

        while(parentindex >= 0 && heap[index].compareTo(heap[parentindex]) > 0){
            swap(index,parentindex);
            index = parentindex;
            parentindex = getParent(index);
        }
    }

    private void fixDownward(int lastElemIndex) {

        //if there was only one element and we deleted it
        if(lastElemIndex == -1)return;

        int index = 0;
        while(index <= lastElemIndex){
            int leftChildIndex = getLeftChild(index);
            int rightChildIndex = getRightChild(index);

            //if there was only 2 elements and we deleted one of them
            if(leftChildIndex > lastElemIndex)break;

            int childToSwap = rightChildIndex > lastElemIndex? leftChildIndex 
                              :heap[leftChildIndex].compareTo(heap[rightChildIndex]) > 0?
                              leftChildIndex : rightChildIndex;
            if(heap[index].compareTo(heap[childToSwap]) > 0)break;
            swap(childToSwap,index);
            index = childToSwap;
        }
    }

    private void swap(int firstIndex,int secondIndex){
        T temp = heap[firstIndex];
        heap[firstIndex] = heap[secondIndex];
        heap[secondIndex] = temp;
    }

}
