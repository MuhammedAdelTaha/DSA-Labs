package com.example.SortingALgorithms;

import java.util.ArrayList;

public class MergeSort {

    private ArrayList<int[]> intermediateArrays = new ArrayList<>();
    private int intermediate;

    public MergeSort(int arr[],int inter){
        intermediate = inter;
        Sort(arr);
    }

    public void Sort(int[] array) {
        if (array.length == 1)
            return;

        int length1 = array.length / 2;
        int length2 = array.length - length1;

        int[] a = new int[length1];
        int[] b = new int[length2];

        for (int i = 0; i < length1; i++)
            a[i] = array[i];

        for (int i = 0; i < length2; i++)
            b[i] = array[length1 + i];

        Sort(a);
        Sort(b);
        
        int[] merged = new int[a.length + b.length];
        
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j])
                merged[k++] = a[i++];
            else
                merged[k++] = b[j++];
        }

        while (i < a.length)
            merged[k++] = a[i++];

        while (j < b.length)
            merged[k++] = b[j++];
        
        for (int l = 0; l < array.length; l++)
            array[l] = merged[l];

        if(intermediate == 1)
            intermediateArrays.add(array);
    }

    public ArrayList<int[]> getIntermediateArrays() {
        return intermediateArrays;
    }
}


