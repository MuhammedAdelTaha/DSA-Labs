package com.example;

import static org.junit.Assert.assertTrue;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import org.junit.*;
import com.example.Hashing.NSquareSpaceHash;
import com.example.Hashing.StaticNSpace;

public class AppTest 
{
    String path = "files/";

    @Test
    public void checkTime(){

        String filePath = path+ "d1.txt";
        String[] words = readFile(filePath);

        long NstartTime = System.nanoTime();
        StaticNSpace Nhash = new StaticNSpace(words.length);
        Nhash.batchInsert(words);
        long NendTime   = System.nanoTime();

        long NtotalTime = NendTime - NstartTime; 
        
        long N2startTime = System.nanoTime();
        NSquareSpaceHash Nsquared = new NSquareSpaceHash(words.length);
        Nsquared.batchInsert(words);
        long N2endTime   = System.nanoTime();

        long N2totalTime = N2endTime - N2startTime; 

        assertTrue(N2totalTime > NtotalTime);
    }

    @Test
    public void functionallityN(){
        
        boolean check = true;
        for(int i=1;i<=7;i++){
            String p = path+"test"+i+".txt";
            String[] words = readFile(p);

            HashSet<String> mp = new HashSet<String>();
            mp.addAll(Arrays.asList(words));

            StaticNSpace Nhash = new StaticNSpace(words.length);
            Nhash.batchInsert(words);
            
            check = mp.size() == Nhash.size();    
            Random r = new Random(words.length);

            for(int j = 0;j<words.length/2;j++){

                int idx = r.nextInt(words.length);

                if(mp.contains(words[idx]) && !Nhash.search(words[idx]).getKey())
                {
                    check = false;
                }                
            } 
        }

        assertTrue(check); 
    }

    @Test
    public void functionallityN2(){

        boolean check = true;
        for(int i=1;i<=7;i++){
            String p = path+i+".txt";
            String[] words = readFile(p);

            HashSet<String> mp = new HashSet<String>();
            mp.addAll(Arrays.asList(words));

            NSquareSpaceHash Nsquared = new NSquareSpaceHash(words.length);
            Nsquared.batchInsert(words);
            
            check = mp.size() == Nsquared.size();    
            Random r = new Random(words.length);

            for(int j = 0;j<words.length/2;j++){

                int idx = r.nextInt(words.length);

                if(mp.contains(words[idx]) && !Nsquared.search(words[idx]).getKey())
                {
                    check = false;
                }                 
            } 
        }

        assertTrue(check); 
    }

    @Test
    public void testSize(){
        String p = path+"test1.txt";
        String[] words = readFile(p);
        String p1 = path+"test2.txt";
        String[] words1 = readFile(p1);

        StaticNSpace Nhash = new StaticNSpace(words.length + words1.length);
        Nhash.batchInsert(words);
        Nhash.batchInsert(words1);

        assertTrue(Nhash.size() == words.length + words1.length);
    }

    @Test
    public void testDelete(){
        String p = path+"test1.txt";
        String[] words = readFile(p);
        String p1 = path+"test2.txt";
        String[] words1 = readFile(p1);


        NSquareSpaceHash Nsquared = new NSquareSpaceHash(words.length + words1.length);
        Nsquared.batchInsert(words);
        Nsquared.batchInsert(words1);

        for(String x:words) Nsquared.delete(x);

        boolean check = true;
        //Check if all Strings in words are all deleted
        for(String x:words)
            if(Nsquared.search(x).getKey()) 
                check = false;
        
        //Check if all Strings in words1 are all inserted
        for(String x:words1)
            if(!Nsquared.search(x).getKey()) 
                check = false;
        
        assertTrue(check);
    }

    @Test
    public void testDelete1(){
        String p = path+"test6.txt";
        String[] words = readFile(p);

        NSquareSpaceHash Nsquared = new NSquareSpaceHash(words.length);
        Nsquared.batchInsert(words);

        assertTrue(true);
    }


    public static String[] readFile(String filePath) {
        ArrayList<String> stringList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                stringList.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return stringList.toArray(new String[0]);
    }
}