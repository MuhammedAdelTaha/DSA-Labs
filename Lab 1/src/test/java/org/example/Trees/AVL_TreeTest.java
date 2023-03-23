package org.example.Trees;

import junit.framework.TestCase;
import org.junit.Test;

public class AVL_TreeTest extends TestCase {

    @Test
    public void testInsert() {
        AVL_Tree<String> avlTree = new AVL_Tree<>();
        avlTree.insert("a");
        assertEquals(false, avlTree.insert("a"));
    }

    @Test
    public void testDelete() {
        AVL_Tree<String> avlTree = new AVL_Tree<>();
        avlTree.insert("b");
        assertEquals(false, avlTree.delete("a"));
    }

    @Test
    public void testSearch() {
        AVL_Tree<String> avlTree = new AVL_Tree<>();
        avlTree.insert("b");
        assertEquals(false, avlTree.search("a"));
    }

    @Test
    public void testSize() {
        AVL_Tree<String> avlTree = new AVL_Tree<>();
        avlTree.insert("a");avlTree.insert("a");avlTree.insert("a");avlTree.insert("a");
        assertEquals(1, avlTree.size());
    }

    @Test
    public void testHeight1() {
        AVL_Tree<String> avlTree = new AVL_Tree<>();
        avlTree.insert("a");avlTree.insert("b");
        assertEquals(2, avlTree.height());
    }
    @Test
    public void testHeight2() {
        AVL_Tree<String> avlTree = new AVL_Tree<>();
        avlTree.insert("a");avlTree.insert("b");avlTree.insert("c");avlTree.insert("d");
        assertEquals(3, avlTree.height());
    }
    @Test
    public void testHeight3() {
        AVL_Tree<String> avlTree = new AVL_Tree<>();
        avlTree.insert("a");avlTree.insert("b");avlTree.insert("c");avlTree.insert("c");
        assertEquals(2, avlTree.height());
    }
}