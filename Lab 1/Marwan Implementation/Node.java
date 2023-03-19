package Self_BalancedTrees;

public class Node<T extends Comparable<T>>{
    private T data;
    private boolean color = false; //false->Red  true->black
    private Node<T> leftChild,rightChild,Parent;
    private int height = 1;

    public Node(T data) {
        this.data = data;
    }
    public Node(int i) {
        this.data = (T)data;
    }

    public int getHeight() {
        return height;
    }
    public void setHeight(int height) {
        this.height = height;
    }
    public T getData() {
        return data;
    }
    public void setData(T data) {
        this.data = data;
    }
    public boolean getColor() {
        return color;
    }
    public void setColor(boolean color) {
        this.color = color;
    }
    public Node<T> getLeftChild() {
        return leftChild;
    }
    public void setLeftChild(Node<T> leftChild) {
        this.leftChild = leftChild;
    }
    public Node<T> getRightChild() {
        return rightChild;
    }
    public void setRightChild(Node<T> rightChild) {
        this.rightChild = rightChild;
    }
    public Node<T> getParent() {
        return Parent;
    }
    public void setParent(Node<T> parent) {
        Parent = parent;
    }
    public void flipColor() {
        setColor(color? false:true);
    }
    public boolean isLeftChild(){
        return this == Parent.getLeftChild();
    }
    public Node<T> getSibling() {
        return this.isLeftChild()?Parent.getRightChild():Parent.getLeftChild();
    }
}