package com.example;

import com.example.SortingALgorithms.CountingSort;

public class App 
{
    final static int MaxSize = 10;
    public static void main( String[] args )
    {
        int arr[] = new int[MaxSize+1];

        for(int i=MaxSize;i>=0;i--){
            arr[MaxSize - i] = i;
        }


        int a[] = {5,3,2,1,4,0};

        CountingSort.countSort(a);

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println("");
    }
}
