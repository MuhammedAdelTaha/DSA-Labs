package com.example.SortingALgorithms;

public class BubbleSort {

    public static void Sort(int A[]) {
        int swapFlag = 1;  // this variable keeps track of whether to continue sorting or exit
      
        int i,j,arraySize = A.length;
        for(i = 0; i < arraySize; i++) {
            if(swapFlag == 0)break;
            
            swapFlag=0;
            for(j = 0; j < arraySize-1-i; j++){
                if(A[j] > A[j+1]) {
                    swap(A, j, j+1);
                    swapFlag=1;
                }
            }
        }
    }
    
    private static void swap(int A[],int firstIndex,int secondIndex){
        int temp = A[firstIndex];
        A[firstIndex] = A[secondIndex];
        A[secondIndex] = temp;
    }
}