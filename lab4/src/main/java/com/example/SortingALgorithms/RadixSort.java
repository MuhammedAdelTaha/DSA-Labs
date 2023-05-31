package com.example.SortingALgorithms;

import java.util.ArrayList;
import java.util.Arrays;

public class RadixSort {

    private ArrayList<int[]> intermediateArrays = new ArrayList<>();
    private int intermediate;
    //O(d*(n+K))

    public RadixSort(int a[],int inter){
        intermediate = inter;
        if(inter == 1) intermediateArrays.add(a.clone());
        Sort(a);
    }

    private void Sort(int arr[]){

        int Max = Arrays.stream(arr).max().getAsInt();

        for(int pos=1;Max/pos>0;pos*=10) countSort(arr, pos);
    }

    private void countSort(int arr[],int pos){

        int count[] = new int[10];
        int B[] = new int[arr.length];

        for(int i=0;i<arr.length;i++){
            count[(arr[i]/pos)%10]++;
        }

        for(int i=1;i<10;i++){
            count[i]+=count[i-1];
        }

        for(int i=arr.length-1;i>=0;i--){
            B[--count[(arr[i]/pos)%10]] = arr[i];
        }

        for(int i=0;i<arr.length;i++){
            arr[i] = B[i];
        }

        if(intermediate == 1) 
            intermediateArrays.add(arr.clone());
    }

    public ArrayList<int[]> getIntermediateArrays() {
        return intermediateArrays;
    }
}
