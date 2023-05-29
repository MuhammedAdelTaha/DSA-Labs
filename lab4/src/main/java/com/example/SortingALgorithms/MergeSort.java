package com.example.SortingALgorithms;

import java.util.ArrayList;

public class MergeSort {

    private ArrayList<int[]> intermediateArrays = new ArrayList<>();
    private int intermediate;

    public MergeSort(int arr[],int inter){
        intermediate = inter;
        Sort(arr,0,arr.length-1);
    }

    public void Sort(int arr[], int low, int high) {
        int mid;

        if (low < high) {
            mid = (low + high) / 2;
            Sort(arr, low, mid);
            Sort(arr, mid + 1, high);
            merge(arr, low, mid, high);
        }
    }

    private void merge(int arr[],int low,int mid,int high){
        int i = low, l = low, r = mid+1, k;
        int temp[] = new int[arr.length];
       
        while((l<=mid)&&(r<=high)){
            if(arr[l]<=arr[r]){
                temp[i]=arr[l];
                l++;
            }
            else{
                temp[i]=arr[r];
                r++;
            }
            i++;
        }

        if(l>mid){
            for(k=r; k<=high; k++){
                temp[i]=arr[k];
                i++;
            }
        }
        else{
            for(k=l; k<=mid; k++){
                temp[i]=arr[k];
                i++;
            }
        }

        for(k=low; k<=high; k++){
            arr[k]=temp[k];
        }

        if(intermediate == 1)
            intermediateArrays.add(temp);
    }

    public ArrayList<int[]> getIntermediateArrays() {
        return intermediateArrays;
    }
}


