package com.example.Hashing;

import java.util.AbstractMap;
import java.util.ArrayList;

public interface Hash {
    long preHash(String s);
    int size();
    boolean insert(String value);
    boolean delete(String value);
    ArrayList<String> batchInsert(String[] values);
    AbstractMap.SimpleEntry<Boolean, Integer> search(String value);
}
