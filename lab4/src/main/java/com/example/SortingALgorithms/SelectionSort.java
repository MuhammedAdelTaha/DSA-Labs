package com.example.SortingALgorithms;

public class SelectionSort {
    
    public static void Sort(int A[])
    {
        int n = A.length;
        for(int i=0;i<n-1;i++){
            int minIndex = getMinIndex(A,i);
            swap(A,i,minIndex);
        }
    }

    private static int getMinIndex(int A[],int index)
    {
        int n = A.length;
        int mini = Integer.MAX_VALUE;
        int minIndex = 0;
        for(int i = index;i<n;i++){
            if(A[i] < mini){
                mini = A[i];
                minIndex = i;
            }
        }
        return minIndex;
    }

    private static void swap(int A[],int firstIndex,int secondIndex){
        int temp = A[firstIndex];
        A[firstIndex] = A[secondIndex];
        A[secondIndex] = temp;
    }
}
