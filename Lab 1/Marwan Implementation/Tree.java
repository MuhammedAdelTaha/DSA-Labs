package Self_BalancedTrees;

public interface Tree<T extends Comparable<T>> {
    Tree<T> insert(T data);

    void delete(T data);

    void Traverse();

    T getMax();

    T getMin();

    Node<T> searchNode(T data);

    boolean isEmpty();
}
