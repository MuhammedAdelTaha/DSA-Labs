package com.example.SortingALgorithms;

public class InsertionSort {
    
    public static void Sort( int a[], int size )
    {
        int i;
        for( i = 1; i < size; i++ ){
            int temp = a[ i ];
            
            // find the insertion location and move all larger elements up
            int pos = i;
            while (temp < a[pos-1] && pos>0){
                a[pos] = a[pos-1];
                pos--;
            }
            
            // insert the element
            a[pos] = temp;
        }
    }
}
