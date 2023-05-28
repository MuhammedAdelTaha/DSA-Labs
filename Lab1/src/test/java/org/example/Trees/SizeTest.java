package org.example.Trees;

import java.util.Random;

public class SizeTest {

    
    public static void main(String[] args) {
        
        int n = 10000;
        long avlTime = 0;
        long redBlackTime = 0;
        long avlHeight = 0;
        long redBlackHeight = 0;
        Random r = new Random();
        for (int j = 0; j < 100000; j++) {
            AVL_Tree<Integer> avlTree = new AVL_Tree<>();
            RedBlackTree<Integer> redBlackTree = new RedBlackTree<>();
            int integer = 0;
            for (int i = 0; i < n; i++) {
                integer = r.nextInt(1000000000);
                avlTree.insert(integer);
                redBlackTree.insert(integer);
            }
            avlHeight += avlTree.height();
            avlTree.delete(integer);
            avlTime += avlTree.getLastOpTime();

            redBlackHeight += redBlackTree.height();
            redBlackTree.delete(integer);
            redBlackTime += redBlackTree.getLastOpTime();
        }

        System.out.println((double)avlTime / 100000 + " " + (double)redBlackTime / 100000);
        System.out.println((double)avlHeight / 100000 + " " + (double)redBlackHeight / 100000);
    }
}
