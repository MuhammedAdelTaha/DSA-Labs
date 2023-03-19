package Self_BalancedTrees;

public class AVL_Tree <T extends Comparable<T>> implements Tree<T>{

    private Node<T> root;
    
    @Override
    public Tree<T> insert(T data) {
        root = insert(data, root);
        return this;
    }

    private Node<T> insert(T data, Node<T> node) {
        if (node == null)return new Node<>(data);
        
        if (data.compareTo(node.getData()) < 0) {
            node.setLeftChild(insert(data, node.getLeftChild()));
        } else if (data.compareTo(node.getData()) > 0) {
            node.setRightChild(insert(data, node.getRightChild()));
        } else {
            return node;
        }
        updateHeight(node);
        return applyRotation(node);
    }

    @Override
    public void delete(T data) {
        root = delete(data, root);
    }

    public Node<T> delete(T data,Node<T> node) {
        if(node == null)return  null;

        if(data.compareTo(node.getData()) < 0){
            node.setLeftChild(delete(data, node.getLeftChild()));
        }else if(data.compareTo(node.getData()) > 0){
            node.setRightChild(delete(data, node.getRightChild()));
        }else{
            
            // on child or no children
            if(node.getLeftChild() == null) return node.getRightChild();
            else if(node.getRightChild() == null) return node.getLeftChild();
            //Two children
            node.setData(getMax(node.getLeftChild()));
            node.setLeftChild((delete(node.getData(), node.getLeftChild())));;

        }
        updateHeight(node);
        return applyRotation(node);
    }

    private Node<T> applyRotation(Node<T> node){
        int balance = balanceFactor(node);

        if(balance > 1){
            if(balanceFactor(node.getLeftChild()) < 0){
                node.setLeftChild(rotateLeft(node.getLeftChild()));
            }
            return rotateRight(node);
        }

        if(balance < -1){
            if(balanceFactor(node.getRightChild()) > 0){
                node.setRightChild(rotateRight(node.getRightChild()));
            }
            return rotateLeft(node);
        }
        
        return node;
    }

    private Node<T> rotateRight(Node<T> node) {
        Node<T> leftChild = node.getLeftChild();
      
        node.setLeftChild(leftChild.getRightChild());
        leftChild.setRightChild(node);
      
        updateHeight(node);
        updateHeight(leftChild);
      
        return leftChild;
    }

    private Node<T> rotateLeft(Node<T> node) {
        Node<T> rightChild = node.getRightChild();
      
        node.setRightChild(rightChild.getLeftChild());
        rightChild.setLeftChild(node);
      
        updateHeight(node);
        updateHeight(rightChild);
      
        return rightChild;
    }

    private int height(Node<T> node) {
        return node != null ? node.getHeight() : 0;
    }
    
    private void updateHeight(Node<T> node) {
        int leftChildHeight = height(node.getLeftChild());
        int rightChildHeight = height(node.getRightChild());
        node.setHeight(Math.max(leftChildHeight, rightChildHeight) + 1);
    }

    private int balanceFactor(Node<T> node) {
        return node != null? height(node.getLeftChild()) - height(node.getRightChild()):0;
    }

    @Override
    public Node<T> searchNode(T key) {
        Node<T> node = root;

        while (node != null) {
          if (key.compareTo(node.getData()) == 0) {
            return node;
          } else if (key.compareTo(node.getData()) < 0) {
            node = node.getLeftChild();
          } else {
            node = node.getRightChild();
          }
        }
      
        return null;
    }

    @Override
    public void Traverse() {
        traverseInOrder(root);
    }

    private void traverseInOrder(Node<T> node) {
        if (node == null)return;

        traverseInOrder(node.getLeftChild());
        System.out.print(node.getData()+" -> ");
        traverseInOrder(node.getRightChild());
    }

    @Override
    public T getMax() {
        if (isEmpty()) return null;
        
        return getMax(root);
    }

    private T getMax(Node<T> node) {
        if (node.getRightChild() != null) {
            return getMax(node.getRightChild());
        }
        return node.getData();
    }

    @Override
    public T getMin() {
        if (isEmpty()) return null;
        
        return getMin(root);
    }

    private T getMin(Node<T> node) {
        if (node.getLeftChild() != null) {
            return getMin(node.getLeftChild());
        }
        return node.getData();
    }

    @Override
    public boolean isEmpty() {
        return root == null;
    }

    public Node<T> getRoot() {
        return root;
    }
}