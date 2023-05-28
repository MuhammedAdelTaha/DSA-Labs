package com.example.SortingALgorithms;

public class HeapSort {

     // O(NLog(N))
    public static void Sort(int arr[])
    {
        int n = arr.length;

        BUILD_MAX_HEAP(arr);
  
        for (int i = n - 1; i >= 0; i--) {
            // Move current root to end
            swap(arr,i,0);
            // call max heapify on the reduced heap
            Maxheapify(arr, i, 0);
        }
    }

    // O(N)
    private static void BUILD_MAX_HEAP(int arr[])
    {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--)
            Maxheapify(arr, n, i);
    }
  
    //O(Log(N))
    private static void Maxheapify(int arr[], int n, int i)
    {
        int largest = i; // Initialize largest as root
        int l = 2 * i + 1; // left = 2*i + 1
        int r = 2 * i + 2; // right = 2*i + 2
  
        // If left child is larger than root
        if (l < n && arr[l] > arr[largest])
            largest = l;
  
        // If right child is larger than largest so far
        if (r < n && arr[r] > arr[largest])
            largest = r;
  
        // If largest is not root
        if (largest != i) {
            swap(arr,i,largest);
            // Recursively heapify the affected sub-tree
            Maxheapify(arr, n, largest);
        }
    }

    private static void swap(int A[],int firstIndex,int secondIndex){
        int temp = A[firstIndex];
        A[firstIndex] = A[secondIndex];
        A[secondIndex] = temp;
    }
  
    /* A utility function to print array of size n */
    public static void printArray(int arr[])
    {
        int n = arr.length;
        for (int i = 0; i < n; ++i)
            System.out.print(arr[i] + " ");
        System.out.println();
    }
}
