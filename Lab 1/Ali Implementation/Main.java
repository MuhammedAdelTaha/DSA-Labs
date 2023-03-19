public class Main {
    public static void main(String[] args) {
        RedBlackTree<Integer> tree = new RedBlackTree<Integer>();
        tree.insert(41);
        tree.insert(38);
        tree.insert(31);
        tree.insert(12);
        tree.insert(19);
        tree.insert(8);
        tree.delete(8);
        tree.delete(12);
        tree.delete(19);
        tree.delete(31);
        tree.delete(41);
        tree.delete(38);
    }
}
