package com.example;

public class App 
{
    final static int MaxSize = 1000000;
    public static void main( String[] args )
    {
        int arr[] = new int[MaxSize+1];

        for(int i=MaxSize;i>=0;i--){
            arr[MaxSize - i] = i;
        }
    }
}
