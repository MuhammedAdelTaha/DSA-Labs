import java.util.Random;
import java.util.Vector;

public class Main {
    public static void main(String[] args) {
        AVL_Tree<Integer> tree = new AVL_Tree<Integer>();
        Random random = new Random();
        int r;
        Vector<Integer> list = new Vector<Integer>();
        for (int i = 0; i < 50; i++) {
            r = random.nextInt(100);
            if (!list.contains(r)) {
                list.add(r);
                tree.insert(r);
            }
        }
        System.out.println(list);
        while (tree.size() != 0) {
            r = random.nextInt(list.size());
            int element = list.elementAt(r);
            tree.delete(element);
            list.remove(r);
        }
    }
}
