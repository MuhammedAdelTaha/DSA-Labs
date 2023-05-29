package com.example;

import com.example.SortingALgorithms.Sort_Array;

public class App 
{
    public static void main( String[] args )
    {
        String filePath = "lab4/files/test1.txt";
        Sort_Array s = new Sort_Array(filePath);

        s.NonComparisonSort(1);
    }
}
