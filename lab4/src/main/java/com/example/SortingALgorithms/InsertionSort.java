package com.example.SortingALgorithms;

import java.util.ArrayList;

public class InsertionSort {
    
    private ArrayList<int[]> intermediateArrays = new ArrayList<>();
    private int intermediate;

    public InsertionSort(int a[],int inter){
        intermediate = inter;
        if(inter == 1) intermediateArrays.add(a.clone());
        Sort(a,a.length);
    }

    public void Sort(int a[], int size)
    {
        int i;
        for( i = 1; i < size; i++ ){
            int temp = a[ i ];
            
            // find the insertion location and move all larger elements up
            int pos = i;
            while (pos>0 && temp < a[pos-1]){
                a[pos] = a[pos-1];
                pos--;
            }
            // insert the element
            a[pos] = temp;

            if(intermediate == 1)
                intermediateArrays.add(a.clone());
        }
    }

    public ArrayList<int[]> getIntermediateArrays() {
        return intermediateArrays;
    }
}
