package com.example;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.Random;

import org.junit.Test;

import com.example.SortingALgorithms.HeapSort;
import com.example.SortingALgorithms.Sort_Array;

public class AppTest {
    /**
     * Rigorous Test :-)
     */
    @Test
    public void shouldAnswerWithTrue() {
        MaxHeap<Integer> mH = new MaxHeap<>(10);
        mH.MAX_HEAP_INSERT(10);
        mH.MAX_HEAP_INSERT(1);
        mH.MAX_HEAP_INSERT(2);
        mH.MAX_HEAP_INSERT(13);

        mH.HEAP_EXTRACT_MAX();
        mH.HEAP_EXTRACT_MAX();
        mH.HEAP_EXTRACT_MAX();
        mH.HEAP_EXTRACT_MAX();
        assertEquals(true, mH.isEmpty());

        mH.MAX_HEAP_INSERT(13);

        assertEquals(false, mH.isEmpty());
    }

    @Test
    public void insertExtract() {
        MaxHeap<Integer> mH = new MaxHeap<>(10);
        mH.MAX_HEAP_INSERT(10);
        mH.HEAP_EXTRACT_MAX();

        assertTrue(mH.isEmpty());
    }

    /**
     * worst case for heap sort in when the array is reverse sorted O(nlogn)
     */
    @Test
    public void correctenss() {
        int[] java = new int[(int) 1e5];
        int[] heap = new int[(int) 1e5];
        int[] insertion = new int[(int) 1e5];
        int[] merge = new int[(int) 1e5];
        int[] radix = new int[(int) 1e5];

        for (int i = 0; i < 1e5; i++) {
            int random = (int)(Math.random() * Integer.MAX_VALUE);

            java[i] = random;
            heap[i] = random;
            insertion[i] = random;
            merge[i] = random;
            radix[i] = random;
        }

        Arrays.sort(java);
        HeapSort.Sort(heap);
        new Sort_Array(insertion).SimpleSort(0);
        new Sort_Array(merge).EfficientSort(0);
        new Sort_Array(radix).NonComparisonSort(0);

        boolean equal = true;
        for (int i = 0; i < 1e5; i++) {
            if (heap[i] != java[i] || insertion[i] != java[i] || merge[i] != java[i] || radix[i] != java[i]) {
                equal = false;
                break;
            }
        }

        assertTrue(equal);
    }

    /**
     * worst case for heap sort in when the array is reverse sorted O(nlogn)
     */
    @Test
    public void heapWorstCase() {
        int[] reverse = new int[(int) 1e5];
        for (int i = 0; i < 1e5; i++)
            reverse[i] = (int) 1e5 - i - 1;

        Random r = new Random();
        int[] random = new int[(int) 1e5];
        for (int i = 0; i < 1e5; i++)
            random[i] = r.nextInt();

        long worstTime = System.nanoTime();
        HeapSort.Sort(reverse);
        worstTime = System.nanoTime() - worstTime;

        long avgTime = System.nanoTime();
        HeapSort.Sort(random);
        avgTime = System.nanoTime() - avgTime;

        assertTrue(avgTime < worstTime);
    }

    /**
     * best case for heap sort in when the array is sorted O(nlogn)
     */
    @Test
    public void heapBestCase() {
        int[] sorted = new int[(int) 1e5];
        for (int i = 0; i < 1e5; i++)
            sorted[i] = i;
            
        Random r = new Random();
        int[] random = new int[(int) 1e5];
        for (int i = 0; i < 1e5; i++)
            random[i] = r.nextInt();
        
        long avgTime = System.nanoTime();
        HeapSort.Sort(random);
        avgTime = System.nanoTime() - avgTime;

        long bestTime = System.nanoTime();
        HeapSort.Sort(sorted);
        bestTime = System.nanoTime() - bestTime;

        assertTrue(avgTime > bestTime);
    }

    /**
     * worst case for insertion in when the array is reverse sorted O(n^2)
     */
    @Test
    public void insertionWorstCase() {
        int[] reverse = new int[(int) 1e5];
        for (int i = 0; i < 1e5; i++)
            reverse[i] = (int) 1e5 - i - 1;

        Random r = new Random();
        int[] random = new int[(int) 1e5];
        for (int i = 0; i < 1e5; i++)
            random[i] = r.nextInt();

        long avgTime = System.nanoTime();
        new Sort_Array(random).SimpleSort(0);
        avgTime = System.nanoTime() - avgTime;

        long worstTime = System.nanoTime();
        new Sort_Array(reverse).SimpleSort(0);
        worstTime = System.nanoTime() - worstTime;

        assertTrue(avgTime < worstTime);
    }

    /**
     * best case for insertion in when the array is already sorted O(n)
     */
    @Test
    public void insertionBestCase() {
        int[] sorted = new int[(int) 1e5];
        for (int i = 0; i < 1e5; i++)
            sorted[i] = i;

        Random r = new Random();
        int[] random = new int[(int) 1e5];
        for (int i = 0; i < 1e5; i++)
            random[i] = r.nextInt();

        long avgTime = System.nanoTime();
        new Sort_Array(random).SimpleSort(0);
        avgTime = System.nanoTime() - avgTime;

        long bestTime = System.nanoTime();
        new Sort_Array(sorted).SimpleSort(0);
        bestTime = System.nanoTime() - bestTime;

        assertTrue(avgTime > bestTime);
    }

    /**
     * worst case for merge sort is when the elements alternate between left and right subarrats O(nlogn)
     */
    @Test
    public void mergeWorstCase() {
        int[] sorted = new int[(int)1e4];
        for (int i = 0; i < 1e4; i++)
            sorted[i] = i;

        seperate(sorted);

        long worstTime = System.nanoTime();
        new Sort_Array(sorted).EfficientSort(0);
        worstTime = System.nanoTime() - worstTime;

        Random r = new Random();
        int[] random = new int[(int)1e4];
        for (int i = 0; i < 1e4; i++)
            random[i] = r.nextInt();

        long avgTime = System.nanoTime();
        new Sort_Array(random).EfficientSort(0);
        avgTime = System.nanoTime() - avgTime;

        assertTrue(avgTime < worstTime);
    }

    /**
     * best case for merge sort is when the array is already sorted O(nlogn)
     */
    @Test
    public void mergeBestCase() {
        int[] sorted = new int[(int)1e5];
        for (int i = 0; i < 1e5; i++)
            sorted[i] = i;

        Random r = new Random();
        int[] random = new int[(int)1e5];
        for (int i = 0; i < 1e5; i++)
            random[i] = r.nextInt();

        long avgTime = System.nanoTime();
        new Sort_Array(random).EfficientSort(0);
        avgTime = System.nanoTime() - avgTime;

        long bestTime = System.nanoTime();
        new Sort_Array(sorted).EfficientSort(0);
        bestTime = System.nanoTime() - bestTime;

        assertTrue(avgTime > bestTime);
    }

    /**
     * worst case for radix sort is when all elements of the array have the same number of digits except for one with a larger number of digits
     */
    @Test
    public void radixWorstCase() {
        int[] arr = new int[(int)1e5];
        
        for (int i = 0; i < 1e5; i++) {
            arr[i] = (int)(Math.random() * 900) + 100;
        }

        arr[(int)1e5 - 1] = Integer.MAX_VALUE;

        long worstTime = System.nanoTime();
        new Sort_Array(arr).NonComparisonSort(0);
        worstTime = System.nanoTime() - worstTime;

        int[] random = new int[(int)1e5];
        for (int i = 0; i < 1e5; i++)
            random[i] = (int)(Math.random() * Integer.MAX_VALUE);

        long avgTime = System.nanoTime();
        new Sort_Array(random).NonComparisonSort(0);
        avgTime = System.nanoTime() - avgTime;

        assertTrue(avgTime < worstTime);
    }

    /**
     * best case for radix sort is when all elements of the array have the same number of digits preferably small number of digits O(nk)
     */
    @Test
    public void radixBestCase() {
        int[] threeDigit = new int[(int)1e5];
        for (int i = 0; i < 1e5; i++)
            threeDigit[i] = (int)(Math.random() * 900 + 100);

        long bestTime = System.nanoTime();
        new Sort_Array(threeDigit).NonComparisonSort(0);
        bestTime = System.nanoTime() - bestTime;

        int[] random = new int[(int)1e5];
        for (int i = 0; i < 1e5; i++)
            random[i] = (int)(Math.random() * Integer.MAX_VALUE);

        long avgTime = System.nanoTime();
        new Sort_Array(random).NonComparisonSort(0);
        avgTime = System.nanoTime() - avgTime;

        assertTrue(avgTime > bestTime);
    }

    /**
     * comparison between the 3 algorithms when the array is already sorted
     */
    @Test
    public void timeComparisonSorted() {
        int[] insertion = new int[(int)1e5];
        int[] merge = new int[(int)1e5];
        int[] radix = new int[(int)1e5];

        for (int i = 0; i < 1e5; i++) {
            insertion[i] = i;
            merge[i] = i;
            radix[i] = i;
        }

        long insertionTime = System.currentTimeMillis();
        new Sort_Array(insertion).SimpleSort(0);
        insertionTime = System.currentTimeMillis() - insertionTime;

        long mergeTime = System.currentTimeMillis();
        new Sort_Array(merge).EfficientSort(0);
        mergeTime = System.currentTimeMillis() - mergeTime;

        long radixTime = System.currentTimeMillis();
        new Sort_Array(radix).NonComparisonSort(0);
        radixTime = System.currentTimeMillis() - radixTime;

        assertTrue(insertionTime < radixTime && radixTime < mergeTime);
    }

    /**
     * comparison between the 3 algorithms when the array is reverse sorted
     */
    @Test
    public void timeComparisonReverseSorted() {
        int[] insertion = new int[(int)1e5];
        int[] merge = new int[(int)1e5];
        int[] radix = new int[(int)1e5];

        for (int i = 0; i < 1e5; i++) {
            insertion[i] = (int)1e5 - i - 1;
            merge[i] = (int)1e5 - i - 1;
            radix[i] = (int)1e5 - i - 1;
        }

        long insertionTime = System.nanoTime();
        new Sort_Array(insertion).SimpleSort(0);
        insertionTime = System.nanoTime() - insertionTime;

        long mergeTime = System.nanoTime();
        new Sort_Array(merge).EfficientSort(0);
        mergeTime = System.nanoTime() - mergeTime;

        long radixTime = System.nanoTime();
        new Sort_Array(radix).NonComparisonSort(0);
        radixTime = System.nanoTime() - radixTime;

        assertTrue(radixTime < mergeTime && mergeTime < insertionTime);
    }

    /**
     * comparison between the 3 algorithms in merge sort worst case
     */
    @Test
    public void timeComparisonMergeWorstCase() {
        int[] insertion = new int[(int)1e5];
        int[] merge = new int[(int)1e5];
        int[] radix = new int[(int)1e5];

        for (int i = 0; i < 1e5; i++) {
            insertion[i] = i;
            merge[i] = i;
            radix[i] = i;
        }

        seperate(insertion);
        seperate(merge);
        seperate(radix);

        insertion[(int)1e5 - 1] = Integer.MAX_VALUE;
        merge[(int)1e5 - 1] = Integer.MAX_VALUE;
        radix[(int)1e5 - 1] = Integer.MAX_VALUE;

        long insertionTime = System.nanoTime();
        new Sort_Array(insertion).SimpleSort(0);
        insertionTime = System.nanoTime() - insertionTime;

        long mergeTime = System.nanoTime();
        new Sort_Array(merge).EfficientSort(0);
        mergeTime = System.nanoTime() - mergeTime;

        long radixTime = System.nanoTime();
        new Sort_Array(radix).NonComparisonSort(0);
        radixTime = System.nanoTime() - radixTime;

        assertTrue(radixTime < mergeTime && mergeTime < insertionTime);
    }

    /**
     * comparison between the 3 algorithms in radix sort worst case
     */
    @Test
    public void timeComparisonRadixWorstCase() {
        int[] insertion = new int[(int)1e5];
        int[] merge = new int[(int)1e5];
        int[] radix = new int[(int)1e5];

        for (int i = 0; i < 1e5; i++) {
            insertion[i] = (int)(Math.random() * 900 + 100);
            merge[i] = (int)(Math.random() * 900 + 100);
            radix[i] = (int)(Math.random() * 900 + 100);
        }

        insertion[(int)1e5 - 1] = Integer.MAX_VALUE;
        merge[(int)1e5 - 1] = Integer.MAX_VALUE;
        radix[(int)1e5 - 1] = Integer.MAX_VALUE;
        
        long insertionTime = System.nanoTime();
        new Sort_Array(insertion).SimpleSort(0);
        insertionTime = System.nanoTime() - insertionTime;

        long mergeTime = System.nanoTime();
        new Sort_Array(merge).EfficientSort(0);
        mergeTime = System.nanoTime() - mergeTime;

        long radixTime = System.nanoTime();
        new Sort_Array(radix).NonComparisonSort(0);
        radixTime = System.nanoTime() - radixTime;

        assertTrue(radixTime < mergeTime && radixTime < insertionTime);
    }

    /**
     * comparison between the 3 algorithms when the array contains random elements (average case)
     */
    @Test
    public void timeComparisonRandom() {
        int[] insertion = new int[(int)1e5];
        int[] merge = new int[(int)1e5];
        int[] radix = new int[(int)1e5];

        for (int i = 0; i < 1e5; i++) {
            int random = (int)(Math.random() * Integer.MAX_VALUE);
            insertion[i] = random;
            merge[i] = random;
            radix[i] = random;
        }

        long insertionTime = System.nanoTime();
        new Sort_Array(insertion).SimpleSort(0);
        insertionTime = System.nanoTime() - insertionTime;

        long mergeTime = System.nanoTime();
        new Sort_Array(merge).EfficientSort(0);
        mergeTime = System.nanoTime() - mergeTime;

        long radixTime = System.nanoTime();
        new Sort_Array(radix).NonComparisonSort(0);
        radixTime = System.nanoTime() - radixTime;

        assertTrue(radixTime < mergeTime && mergeTime < insertionTime);
    }

    @Test
    public void averageTime10() {
        final int n = 10;
        final int iterations = 10000;
        
        long insertionTime = 0;
        long mergeTime = 0;
        long heapTime = 0;
        long radixTime = 0;
        
        for (int k = 0; k < iterations; k++) {
            int[] insertion = new int[n];
            int[] merge = new int[n];
            int[] heap = new int[n];
            int[] radix = new int[n];

            for (int i = 0; i < n; i++) {
                int random = (int)(Math.random() * Integer.MAX_VALUE);
                insertion[i] = random;
                merge[i] = random;
                heap[i] = random;
                radix[i] = random;
            }
        
            long iTime = System.nanoTime();
            new Sort_Array(insertion).SimpleSort(0);
            iTime = System.nanoTime() - iTime;
            insertionTime += iTime;

            long mTime = System.nanoTime();
            new Sort_Array(merge).EfficientSort(0);
            mTime = System.nanoTime() - mTime;
            mergeTime += mTime;

            long hTime = System.nanoTime();
            HeapSort.Sort(heap);
            hTime = System.nanoTime() - hTime;
            heapTime += hTime;
            
            long rTime = System.nanoTime();
            new Sort_Array(radix).NonComparisonSort(0);
            rTime = System.nanoTime() - rTime;
            radixTime += rTime;
        }

        System.out.println("insertion = " + (float)insertionTime / iterations);
        System.out.println("merge = " + (float)mergeTime / iterations);
        System.out.println("heap = " + (float)heapTime / iterations);
        System.out.println("radix = " + (float)radixTime / iterations);
    }

    @Test
    public void averageTime100() {
        final int n = 100;
        final int iterations = 10000;
        
        long insertionTime = 0;
        long mergeTime = 0;
        long heapTime = 0;
        long radixTime = 0;
        
        for (int k = 0; k < iterations; k++) {
            int[] insertion = new int[n];
            int[] merge = new int[n];
            int[] heap = new int[n];
            int[] radix = new int[n];

            for (int i = 0; i < n; i++) {
                int random = (int)(Math.random() * Integer.MAX_VALUE);
                insertion[i] = random;
                merge[i] = random;
                heap[i] = random;
                radix[i] = random;
            }
        
            long iTime = System.nanoTime();
            new Sort_Array(insertion).SimpleSort(0);
            iTime = System.nanoTime() - iTime;
            insertionTime += iTime;

            long mTime = System.nanoTime();
            new Sort_Array(merge).EfficientSort(0);
            mTime = System.nanoTime() - mTime;
            mergeTime += mTime;

            long hTime = System.nanoTime();
            HeapSort.Sort(heap);
            hTime = System.nanoTime() - hTime;
            heapTime += hTime;
            
            long rTime = System.nanoTime();
            new Sort_Array(radix).NonComparisonSort(0);
            rTime = System.nanoTime() - rTime;
            radixTime += rTime;
        }

        System.out.println("insertion = " + (float)insertionTime / iterations);
        System.out.println("merge = " + (float)mergeTime / iterations);
        System.out.println("heap = " + (float)heapTime / iterations);
        System.out.println("radix = " + (float)radixTime / iterations);
    }

    @Test
    public void averageTime1000() {
        final int n = 1000;
        final int iterations = 10000;
        
        long insertionTime = 0;
        long mergeTime = 0;
        long heapTime = 0;
        long radixTime = 0;
        
        for (int k = 0; k < iterations; k++) {
            int[] insertion = new int[n];
            int[] merge = new int[n];
            int[] heap = new int[n];
            int[] radix = new int[n];

            for (int i = 0; i < n; i++) {
                int random = (int)(Math.random() * Integer.MAX_VALUE);
                insertion[i] = random;
                merge[i] = random;
                heap[i] = random;
                radix[i] = random;
            }
        
            long iTime = System.nanoTime();
            new Sort_Array(insertion).SimpleSort(0);
            iTime = System.nanoTime() - iTime;
            insertionTime += iTime;

            long mTime = System.nanoTime();
            new Sort_Array(merge).EfficientSort(0);
            mTime = System.nanoTime() - mTime;
            mergeTime += mTime;

            long hTime = System.nanoTime();
            HeapSort.Sort(heap);
            hTime = System.nanoTime() - hTime;
            heapTime += hTime;
            
            long rTime = System.nanoTime();
            new Sort_Array(radix).NonComparisonSort(0);
            rTime = System.nanoTime() - rTime;
            radixTime += rTime;
        }

        System.out.println("insertion = " + (float)insertionTime / iterations);
        System.out.println("merge = " + (float)mergeTime / iterations);
        System.out.println("heap = " + (float)heapTime / iterations);
        System.out.println("radix = " + (float)radixTime / iterations);
    }

    @Test
    public void averageTime10000() {
        final int n = 10000;
        final int iterations = 10000;
        
        long insertionTime = 0;
        long mergeTime = 0;
        long heapTime = 0;
        long radixTime = 0;
        
        for (int k = 0; k < iterations; k++) {
            int[] insertion = new int[n];
            int[] merge = new int[n];
            int[] heap = new int[n];
            int[] radix = new int[n];

            for (int i = 0; i < n; i++) {
                int random = (int)(Math.random() * Integer.MAX_VALUE);
                insertion[i] = random;
                merge[i] = random;
                heap[i] = random;
                radix[i] = random;
            }
        
            long iTime = System.nanoTime();
            new Sort_Array(insertion).SimpleSort(0);
            iTime = System.nanoTime() - iTime;
            insertionTime += iTime;

            long mTime = System.nanoTime();
            new Sort_Array(merge).EfficientSort(0);
            mTime = System.nanoTime() - mTime;
            mergeTime += mTime;

            long hTime = System.nanoTime();
            HeapSort.Sort(heap);
            hTime = System.nanoTime() - hTime;
            heapTime += hTime;
            
            long rTime = System.nanoTime();
            new Sort_Array(radix).NonComparisonSort(0);
            rTime = System.nanoTime() - rTime;
            radixTime += rTime;
        }

        System.out.println("insertion = " + (float)insertionTime / iterations);
        System.out.println("merge = " + (float)mergeTime / iterations);
        System.out.println("heap = " + (float)heapTime / iterations);
        System.out.println("radix = " + (float)radixTime / iterations);
    }

    @Test
    public void averageTime100000() {
        final int n = 100000;
        final int iterations = 10000;
        
        long insertionTime = 0;
        long mergeTime = 0;
        long heapTime = 0;
        long radixTime = 0;
        
        for (int k = 0; k < iterations; k++) {
            int[] insertion = new int[n];
            int[] merge = new int[n];
            int[] heap = new int[n];
            int[] radix = new int[n];

            for (int i = 0; i < n; i++) {
                int random = (int)(Math.random() * Integer.MAX_VALUE);
                insertion[i] = random;
                merge[i] = random;
                heap[i] = random;
                radix[i] = random;
            }
        
            long iTime = System.nanoTime();
            new Sort_Array(insertion).SimpleSort(0);
            iTime = System.nanoTime() - iTime;
            insertionTime += iTime;

            long mTime = System.nanoTime();
            new Sort_Array(merge).EfficientSort(0);
            mTime = System.nanoTime() - mTime;
            mergeTime += mTime;

            long hTime = System.nanoTime();
            HeapSort.Sort(heap);
            hTime = System.nanoTime() - hTime;
            heapTime += hTime;
            
            long rTime = System.nanoTime();
            new Sort_Array(radix).NonComparisonSort(0);
            rTime = System.nanoTime() - rTime;
            radixTime += rTime;
        }

        System.out.println("insertion = " + (float)insertionTime / iterations);
        System.out.println("merge = " + (float)mergeTime / iterations);
        System.out.println("heap = " + (float)heapTime / iterations);
        System.out.println("radix = " + (float)radixTime / iterations);
    }

    

    private static void merge(int[] arr, int[] left, int[] right) {
        int i, j;
        for (i = 0; i < left.length; i++)
            arr[i] = left[i];
        for (j = 0; j < right.length; j++, i++)
            arr[i] = right[j];
    }

    // Pass a sorted array here
    private static void seperate(int[] arr) {

        if (arr.length <= 1)
            return;

        if (arr.length == 2) {
            int swap = arr[0];
            arr[0] = arr[1];
            arr[1] = swap;
            return;
        }

        int m = (arr.length + 1) / 2;
        int left[] = new int[m];
        int right[] = new int[arr.length - m];

        for (int i = 0, j = 0; i < arr.length; i = i + 2, j++)
            left[j] = arr[i];

        for (int i = 1, j = 0; i < arr.length; i = i + 2, j++)
            right[j] = arr[i];

        seperate(left);
        seperate(right);
        merge(arr, left, right);
    }

}
