package com.example.Hashing;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Arrays;
import java.util.Random;

public class StaticNSpace implements Hash {
    int n;                                                      
    int allocatedSize;                                                      // total allocated size of hashtable                                                                 
    int count = 0;
    long[][] table;                                                         // hash table
    byte[][] mainHash;                                                      // hash for the main table to get primary index
    byte[][][] secondaryHashes;                                             // hashes for the secondary hash tables
    private final ArrayList<byte[][]> universalHashes = new ArrayList<>();  // array list of hashes made during execution
    private final long BLANK = Long.MIN_VALUE;
    private final int u = 64;

    public StaticNSpace(int n) {
        this.n = n;
        table = new long[n][0];

        secondaryHashes = new byte[n][][];
        mainHash = makeHash(n);
    }

    public long preHash(String s) {
        long code = 0, p = 1;
        for (int i = s.length() - 1; i >= 0; i--){
            code += s.charAt(i) * p;
            p *= 128;
        }
        return code;
    }

    public int allocatedSize() {
        return allocatedSize;
    }

    public int size() {
        return count;
    }

    public ArrayList<String> batchInsert(String[] values) {
        final int limit = (int)(2.5f * n);
        int sum;
        LinkedList<Long>[] newTable;
        ArrayList<String> notInserted = new ArrayList<>();

        int loop = 0;
        do {
            sum = 0;

            loop++;

            mainHash = makeHash(n);
            
            newTable = new LinkedList[n];
            for (int i = 0; i < newTable.length; i++)
                newTable[i] = new LinkedList<>();

            for (int i = 0; i < table.length; i++) {
                for (int j = 0; j < table[i].length; j++) {
                    if (table[i][j] != BLANK) {
                        int index = hash(mainHash, table[i][j], n);
                        newTable[index].add(table[i][j]);
                    }
                }
            }

            for (String value : values) {
                long key = preHash(value);
                int index = hash(mainHash, key, n);
                if (newTable[index].contains(key)) {
                    if (loop == 1)
                        notInserted.add(value);
                    continue;
                }
                newTable[index].add(key);
            }

            for (int i = 0; i < n; i++)
                sum += newTable[i].size() * newTable[i].size();

            allocatedSize = sum;

        } while (sum > limit);

        for (int i = 0; i < n; i++) {
            table[i] = new long[newTable[i].size() * newTable[i].size()];

            Arrays.fill(table[i], BLANK);

            if (newTable[i].size() > 1) {
                secondaryHashes[i] = getInjectiveFunction(newTable[i], newTable[i].size() * newTable[i].size());
                for (long x : newTable[i]) {
                    int subIndex = hash(secondaryHashes[i], x, (long) newTable[i].size() * newTable[i].size());
                    table[i][subIndex] = x;
                }
            }
            else if (newTable[i].size() == 1)
                table[i][0] = newTable[i].get(0);
        }

        count += values.length - notInserted.size();

        return notInserted;
    }

    public boolean insert(String value) {
        if (search(value).getKey())
            return false;

        count++;

        long key = preHash(value);

        int i = hash(mainHash, key, n);
        int j = 0;

        if (table[i].length == 1)
            j = 0;
        else if (table[i].length == 0) {
            table[i] = new long[1];
            table[i][0] = BLANK;
        }
        else
            j = hash(secondaryHashes[i], key, table[i].length);
        
        if (table[i][j] != BLANK) {
            LinkedList<Long> newSubTable = new LinkedList<>();
            for (var x : table[i])
                if (x != BLANK)
                    newSubTable.add(x);
            
            newSubTable.add(key);

            secondaryHashes[i] = getInjectiveFunction(newSubTable, newSubTable.size() * newSubTable.size());

            table[i] = new long[newSubTable.size() * newSubTable.size()];
            Arrays.fill(table[i], BLANK);

            for (var x : newSubTable) {
                int subIndex = hash(secondaryHashes[i], x, (long) newSubTable.size() * newSubTable.size());
                table[i][subIndex] = x;
            }
        }
        else
            table[i][j] = key;

        return true;
    }

    public boolean delete(String value) {
        if (!search(value).getKey())
            return false;
    
        count--;
        long key = preHash(value);

        int i = hash(mainHash, key, n);
        int j;

        if (table[i].length == 1)
            j = 0;
        else
            j = hash(secondaryHashes[i], key, table[i].length);
    
        table[i][j] = BLANK;
    
        return true;
    }
    
    public AbstractMap.SimpleEntry<Boolean, Integer> search(String value) {
        long key = preHash(value);
        int i = hash(mainHash, key, n);
        int j = 0;

        if (table[i].length == 0)
            return new AbstractMap.SimpleEntry<>(false, null);
        else if (table[i].length == 1)
            j = 0;
        else
            j = hash(secondaryHashes[i], key, table[i].length);

        return new AbstractMap.SimpleEntry<>(table[i][j] == key, null);
    }

    private int hash(byte[][] h, long key, long size) {
        if (h == null)
            return 0;

        int b = (int)Math.ceil(Math.log(size) / Math.log(2));
        byte[] x = new byte[u];

        long keyCopy = key;
        for (int i = 0; i < u; i++) {
            x[i] = (byte)(keyCopy % 2);
            keyCopy /= 2;
        }

        // calculate the hash index and return it
        int hx = 0;
        for (int i = 0; i < b; i++) {
            int bit = 0;
            for (int j = 0; j < u; j++) {
                bit += h[i][j] * x[j];
            }
            bit %= 2;
            hx += bit * (1 << i);
        }
        return hx % (int)size;
    }

    private byte[][] getInjectiveFunction(LinkedList<Long> list, int size) {
        for (var function : universalHashes) {
            if (function.length < Math.ceil(Math.log(size) / Math.log(2)))
                continue;

            boolean collision = false;
            LinkedList<Integer> indices = new LinkedList<>();
            for (var element : list) {
                int index = hash(function, element, size);

                if (indices.contains(index)) {
                    collision = true;
                    break;
                }

                indices.add(index);
            }

            if (!collision)
                return function;
        }

        return makeInjectiveHash(list, size);
    }

    private byte[][] makeInjectiveHash(LinkedList<Long> list, int size) {
        int b = (int)Math.ceil(Math.log(size) / Math.log(2));

        if (size == 1)
            b = 1;

        boolean collision = true;
        while (collision) {
            collision = false;

            byte[][] hash = new byte[b][u];
            Random r = new Random();
            
            for (int i = 0; i < b; i++) {
                for (int j = 0; j < u; j++) {
                    hash[i][j] = (byte)r.nextInt(2);
                }
            }
            
            LinkedList<Integer> indices = new LinkedList<>();
            for (var element : list) {
                int index = hash(hash, element, size);

                if (indices.contains(index)) {
                    collision = true;
                    break;
                }

                indices.add(index);
            }

            if (!collision) {
                universalHashes.add(hash);
                return hash;
            }
        }

        System.err.println("UNREACHABLE CODE!!");
        return null;
    }

    private byte[][] makeHash(int size) {
        int b = (int)Math.ceil(Math.log(size) / Math.log(2));

        if (size == 1)
            b = 1;

        byte[][] hash = new byte[b][u];
        Random r = new Random();
        
        for (int i = 0; i < b; i++)
            for (int j = 0; j < u; j++)
                hash[i][j] = (byte)r.nextInt(2);

        return hash;
    }
}
