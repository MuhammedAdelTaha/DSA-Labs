package com.example;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Unit test for simple App.
 */
public class AppTest 
{
    /**
     * Rigorous Test :-)
     */
    @Test
    public void shouldAnswerWithTrue()
    {
        MaxHeap<Integer> mH = new MaxHeap<>(10);
        mH.MAX_HEAP_INSERT(10);
        mH.MAX_HEAP_INSERT(1);
        mH.MAX_HEAP_INSERT(2);
        mH.MAX_HEAP_INSERT(13);

        mH.HEAP_EXTRACT_MAX();
        mH.HEAP_EXTRACT_MAX();
        mH.HEAP_EXTRACT_MAX();
        mH.HEAP_EXTRACT_MAX();
        assertEquals(true,mH.isEmpty());

        mH.MAX_HEAP_INSERT(13);

        assertEquals(false,mH.isEmpty());
    }
}
