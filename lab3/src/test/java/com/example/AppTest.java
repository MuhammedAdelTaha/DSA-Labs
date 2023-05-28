package com.example;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;

import org.example.Trees.AVL_Tree;
import org.example.Trees.RedBlackTree;
import org.junit.*;

import com.example.Hashing.Hash;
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
    public void SpaceComplexity(){
        String p = path+"test6.txt";
        String[] words = readFile(p);

        NSquareSpaceHash Nsquared = new NSquareSpaceHash(words.length);
        Nsquared.batchInsert(words);

        StaticNSpace Nhash = new StaticNSpace(words.length);
        Nhash.batchInsert(words);

        assertTrue(Nhash.allocatedSize() < Nsquared.allocatedSize());
    }

    @Test
    public void SameWord(){
        String p = path+"sameword.txt";
        String[] words = readFile(p);

        NSquareSpaceHash Nsquared = new NSquareSpaceHash(words.length);
        Nsquared.batchInsert(words);

        StaticNSpace Nhash = new StaticNSpace(words.length);
        Nhash.batchInsert(words);

        assertTrue(Nhash.size() == 1 && Nsquared.size() == 1);
    }

    @Test
    public void ToggleWord(){
        String p = path+"ToggleWord.txt";
        String[] words = readFile(p);

        StaticNSpace Nhash = new StaticNSpace(words.length);
        Nhash.batchInsert(words);

        boolean found1 = Nhash.search("car").getKey();
        boolean deleted = Nhash.delete("car");
        Nhash.insert("car");
        boolean found2 = Nhash.search("car").getKey();

        assertTrue(found1 && deleted && found2);
    }

    @Test
    public void NotInTable(){
        
        String p = path+"d1.txt";
        String[] words = readFile(p);

        StaticNSpace Nhash = new StaticNSpace(words.length);
        Nhash.batchInsert(words);
        
        String[] NotinHash = {"Ali","Marwan","Ziad","capital","Mohammed","Keyboard"};

        boolean found = false;
        for(String s:NotinHash)
          found = Nhash.search(s).getKey();

        assertFalse(found);
    }

    @Test
    public void HTest(){
        String p = path+"insert_words.txt";
        String[] words = readFile(p);

        HashSet<String> s = new HashSet<>();
        s.addAll(Arrays.asList(words));

        StaticNSpace Nhash = new StaticNSpace(words.length);
        Nhash.batchInsert(words);
        
        boolean found = true;
        for(String w:words){
            if(s.contains(w) && !Nhash.search(w).getKey())found = false;
        }
        
        assertTrue(found);
    }

    @Test
    public void AVLvsNhash(){
        String p = path+"test7.txt";
        String[] words = readFile(p);

        long NstartTime = System.currentTimeMillis();
        StaticNSpace Nhash = new StaticNSpace(words.length);
        Nhash.batchInsert(words);
        long NendTime   = System.currentTimeMillis();

        long NtotalTime = NendTime - NstartTime; 

        long AvlstartTime = System.currentTimeMillis();
        AVL_Tree<String> avltree = new AVL_Tree<>();
        for(String s:words)avltree.insert(s);
        long AvlendTime   = System.currentTimeMillis();

        long AvltotalTime = AvlendTime - AvlstartTime;
        
        assertTrue(NtotalTime < AvltotalTime);
    }

    @Test
    public void RBvsNhash(){
        String p = path+"test7.txt";
        String[] words = readFile(p);

        long NstartTime = System.currentTimeMillis();
        StaticNSpace Nhash = new StaticNSpace(words.length);
        Nhash.batchInsert(words);
        long NendTime   = System.currentTimeMillis();

        long NtotalTime = NendTime - NstartTime; 

        long RBstartTime = System.currentTimeMillis();
        AVL_Tree<String> avltree = new AVL_Tree<>();
        for(String s:words)avltree.insert(s);
        long RBendTime   = System.currentTimeMillis();

        long RBtotalTime = RBendTime - RBstartTime;
        
        assertTrue(NtotalTime < RBtotalTime);
    }

    @Test
    public void AVLvsN2hash(){
        String p = path+"test7.txt";
        String[] words = readFile(p);

        long N2startTime = System.currentTimeMillis();
        NSquareSpaceHash N2hash = new NSquareSpaceHash(words.length);
        N2hash.batchInsert(words);
        long N2endTime   = System.currentTimeMillis();

        long N2totalTime = N2endTime - N2startTime; 

        long AvlstartTime = System.currentTimeMillis();
        AVL_Tree<String> avltree = new AVL_Tree<>();
        for(String s:words)avltree.insert(s);
        long AvlendTime   = System.currentTimeMillis();

        long AvltotalTime = AvlendTime - AvlstartTime;
        
        assertTrue(N2totalTime < AvltotalTime);
    }

    @Test
    public void RBvsN2hash(){
        String p = path+"test7.txt";
        String[] words = readFile(p);

        long N2startTime = System.currentTimeMillis();
        NSquareSpaceHash N2hash = new NSquareSpaceHash(words.length);
        N2hash.batchInsert(words);
        long N2endTime   = System.currentTimeMillis();

        long N2totalTime = N2endTime - N2startTime; 

        long RBstartTime = System.currentTimeMillis();
        AVL_Tree<String> avltree = new AVL_Tree<>();
        for(String s:words)avltree.insert(s);
        long RBendTime   = System.currentTimeMillis();

        long RBtotalTime = RBendTime - RBstartTime;
        
        assertTrue(N2totalTime < RBtotalTime);
    }

    @Test
    public void HashVSTrees1e2() {
        String p = path + "test2.txt";
        String[] words = readFile(p);

        AVL_Tree<String> avl = new AVL_Tree<>();
        RedBlackTree<String> rb = new RedBlackTree<>();
        StaticNSpace nSpace = new StaticNSpace(words.length);
        NSquareSpaceHash n2Space = new NSquareSpaceHash(words.length);

        long avlTime = 0, rbTime = 0, nSpaceTime = 0, n2SpaceTime = 0;

        for (String s : words)
            avl.insert(s);
        
        for (String s : words)
            rb.insert(s);

        nSpace.batchInsert(words);
        n2Space.batchInsert(words);
        
        for (String s : words) {
            long t = System.nanoTime();
            avl.search(s);
            t = System.nanoTime() - t;
            avlTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            rb.search(s);
            t = System.nanoTime() - t;
            rbTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            nSpace.search(s);
            t = System.nanoTime() - t;
            nSpaceTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            n2Space.search(s);
            t = System.nanoTime() - t;
            n2SpaceTime += t;
        }

        System.out.println("avl = " + (float)avlTime / words.length);
        System.out.println("rb = " + (float)rbTime / words.length);
        System.out.println("n-space = " + (float)nSpaceTime / words.length);
        System.out.println("n2-space = " + (float)n2SpaceTime / words.length);
    }

    @Test
    public void HashVSTrees1e3() {
        String p = path + "test3.txt";
        String[] words = readFile(p);

        AVL_Tree<String> avl = new AVL_Tree<>();
        RedBlackTree<String> rb = new RedBlackTree<>();
        StaticNSpace nSpace = new StaticNSpace(words.length);
        NSquareSpaceHash n2Space = new NSquareSpaceHash(words.length);

        long avlTime = 0, rbTime = 0, nSpaceTime = 0, n2SpaceTime = 0;

        for (String s : words)
            avl.insert(s);
        
        for (String s : words)
            rb.insert(s);

        nSpace.batchInsert(words);
        n2Space.batchInsert(words);
        
        for (String s : words) {
            long t = System.nanoTime();
            avl.search(s);
            t = System.nanoTime() - t;
            avlTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            rb.search(s);
            t = System.nanoTime() - t;
            rbTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            nSpace.search(s);
            t = System.nanoTime() - t;
            nSpaceTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            n2Space.search(s);
            t = System.nanoTime() - t;
            n2SpaceTime += t;
        }

        System.out.println("avl = " + (float)avlTime / words.length);
        System.out.println("rb = " + (float)rbTime / words.length);
        System.out.println("n-space = " + (float)nSpaceTime / words.length);
        System.out.println("n2-space = " + (float)n2SpaceTime / words.length);
    }

    @Test
    public void HashVSTrees1e4() {
        String p = path + "test4.txt";
        String[] words = readFile(p);

        AVL_Tree<String> avl = new AVL_Tree<>();
        RedBlackTree<String> rb = new RedBlackTree<>();
        StaticNSpace nSpace = new StaticNSpace(words.length);
        NSquareSpaceHash n2Space = new NSquareSpaceHash(words.length);

        long avlTime = 0, rbTime = 0, nSpaceTime = 0, n2SpaceTime = 0;

        for (String s : words)
            avl.insert(s);
        
        for (String s : words)
            rb.insert(s);

        nSpace.batchInsert(words);
        n2Space.batchInsert(words);
        
        for (String s : words) {
            long t = System.nanoTime();
            avl.search(s);
            t = System.nanoTime() - t;
            avlTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            rb.search(s);
            t = System.nanoTime() - t;
            rbTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            nSpace.search(s);
            t = System.nanoTime() - t;
            nSpaceTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            n2Space.search(s);
            t = System.nanoTime() - t;
            n2SpaceTime += t;
        }

        System.out.println("avl = " + (float)avlTime / words.length);
        System.out.println("rb = " + (float)rbTime / words.length);
        System.out.println("n-space = " + (float)nSpaceTime / words.length);
        System.out.println("n2-space = " + (float)n2SpaceTime / words.length);
    }

    @Test
    public void HashVSTrees1e5() {
        String p = path + "test5.txt";
        String[] words = readFile(p);

        AVL_Tree<String> avl = new AVL_Tree<>();
        RedBlackTree<String> rb = new RedBlackTree<>();
        StaticNSpace nSpace = new StaticNSpace(words.length);
        NSquareSpaceHash n2Space = new NSquareSpaceHash(words.length);

        long avlTime = 0, rbTime = 0, nSpaceTime = 0, n2SpaceTime = 0;

        for (String s : words)
            avl.insert(s);
        
        for (String s : words)
            rb.insert(s);

        nSpace.batchInsert(words);
        n2Space.batchInsert(words);
        
        for (String s : words) {
            long t = System.nanoTime();
            avl.search(s);
            t = System.nanoTime() - t;
            avlTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            rb.search(s);
            t = System.nanoTime() - t;
            rbTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            nSpace.search(s);
            t = System.nanoTime() - t;
            nSpaceTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            n2Space.search(s);
            t = System.nanoTime() - t;
            n2SpaceTime += t;
        }

        System.out.println("avl = " + (float)avlTime / words.length);
        System.out.println("rb = " + (float)rbTime / words.length);
        System.out.println("n-space = " + (float)nSpaceTime / words.length);
        System.out.println("n2-space = " + (float)n2SpaceTime / words.length);
    }

    @Test
    public void HashVSTrees1e6() {
        String p = path + "test6.txt";
        String[] words = readFile(p);

        AVL_Tree<String> avl = new AVL_Tree<>();
        RedBlackTree<String> rb = new RedBlackTree<>();
        StaticNSpace nSpace = new StaticNSpace(words.length);
        NSquareSpaceHash n2Space = new NSquareSpaceHash(words.length);

        long avlTime = 0, rbTime = 0, nSpaceTime = 0, n2SpaceTime = 0;

        for (String s : words)
            avl.insert(s);
        
        for (String s : words)
            rb.insert(s);

        nSpace.batchInsert(words);
        n2Space.batchInsert(words);
        
        for (String s : words) {
            long t = System.nanoTime();
            avl.search(s);
            t = System.nanoTime() - t;
            avlTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            rb.search(s);
            t = System.nanoTime() - t;
            rbTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            nSpace.search(s);
            t = System.nanoTime() - t;
            nSpaceTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            n2Space.search(s);
            t = System.nanoTime() - t;
            n2SpaceTime += t;
        }

        System.out.println("avl = " + (float)avlTime / words.length);
        System.out.println("rb = " + (float)rbTime / words.length);
        System.out.println("n-space = " + (float)nSpaceTime / words.length);
        System.out.println("n2-space = " + (float)n2SpaceTime / words.length);
    }

    @Test
    public void HashVSTrees1e7() {
        String p = path + "test7.txt";
        String[] words = readFile(p);

        AVL_Tree<String> avl = new AVL_Tree<>();
        RedBlackTree<String> rb = new RedBlackTree<>();
        StaticNSpace nSpace = new StaticNSpace(words.length);
        NSquareSpaceHash n2Space = new NSquareSpaceHash(words.length);

        long avlTime = 0, rbTime = 0, nSpaceTime = 0, n2SpaceTime = 0;

        for (String s : words)
            avl.insert(s);
        
        for (String s : words)
            rb.insert(s);

        nSpace.batchInsert(words);
        n2Space.batchInsert(words);
        
        for (String s : words) {
            long t = System.nanoTime();
            avl.search(s);
            t = System.nanoTime() - t;
            avlTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            rb.search(s);
            t = System.nanoTime() - t;
            rbTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            nSpace.search(s);
            t = System.nanoTime() - t;
            nSpaceTime += t;
        }

        for (String s : words) {
            long t = System.nanoTime();
            n2Space.search(s);
            t = System.nanoTime() - t;
            n2SpaceTime += t;
        }

        System.out.println("avl = " + (float)avlTime / words.length);
        System.out.println("rb = " + (float)rbTime / words.length);
        System.out.println("n-space = " + (float)nSpaceTime / words.length);
        System.out.println("n2-space = " + (float)n2SpaceTime / words.length);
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