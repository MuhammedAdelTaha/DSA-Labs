package com.example;

import com.example.SortingALgorithms.RadixSort;

public class App 
{
    public static void main( String[] args )
    {
        int a[] = {10,27,3,330,4567,200};

        RadixSort.Sort(a);

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println("");
    }
}
