package com.example.SortingALgorithms;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Sort_Array {

    private int[] arr;

    public Sort_Array(String filePath) {
        readFile(filePath);
    }

    public Sort_Array(int[] array) {
        arr = array;
    }

    public void SimpleSort(int interMediate){
        
        InsertionSort IS = new InsertionSort(arr,interMediate);

        if(interMediate == 1)PrintInterMediates(IS.getIntermediateArrays());
        // else PrintArr();
    }

    public void EfficientSort(int interMediate){

        MergeSort ms = new MergeSort(arr,interMediate);

        if(interMediate == 1)PrintInterMediates(ms.getIntermediateArrays());
        // else PrintArr();
    }

    public void NonComparisonSort(int interMediate){
        RadixSort RS = new RadixSort(arr,interMediate);

        if(interMediate == 1)PrintInterMediates(RS.getIntermediateArrays());
        // else PrintArr();
    }

    private void readFile(String filePath){

        File file = new File(filePath);
        try {
            Scanner sc = new Scanner(file);
            String[] numbersArray = sc.nextLine().split(",");
            arr = new int[numbersArray.length];
            for (int i = 0; i < numbersArray.length; i++) {
                arr[i] = Integer.parseInt(numbersArray[i]);
            }  
            sc.close();          
        } catch (FileNotFoundException e) {
           
            e.printStackTrace();
        }
    }

    private void PrintArr() {
       System.out.println(Arrays.toString(arr));
    }

    private void PrintInterMediates(ArrayList<int[]> arrlist){
        arrlist.forEach( a->{
            System.out.println(Arrays.toString(a));
        });
    }
}
