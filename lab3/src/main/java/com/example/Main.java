package com.example;

import com.example.Hashing.Hash;
import com.example.Hashing.StaticNSpace;

public class Main {
    public static void main(String[] args) {

        int n = 4;
        Hash h = new StaticNSpace(n);

        var y = h.insert("Hello");
        h.insert("Hello");
        int x = 1;
    }
}
