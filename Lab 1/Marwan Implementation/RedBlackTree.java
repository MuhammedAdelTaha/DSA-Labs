package Self_BalancedTrees;

public class RedBlackTree <T extends Comparable<T>> implements Tree<T> {

    private Node<T> root;

    private class NilNode extends Node<T>{
        private NilNode() {
          super(0);
          this.setColor(true);
        }
    }

    @Override
    public Tree<T> insert(T data) {

        Node<T> node = root;
        Node<T> parent = null;

        while (node != null) {
            parent = node;
            if (data.compareTo(node.getData()) < 0) {
              node = node.getLeftChild();
            } else if (data.compareTo((T) node.getData()) > 0) {
              node = node.getRightChild();
            } else {
              throw new IllegalArgumentException("BST already contains a node with key " + data);
            }
        }

        Node<T> newNode = new Node<>(data);

        if (parent == null) {
            root = newNode;
        } else if (data.compareTo(parent.getData()) < 0) {
            parent.setLeftChild(newNode);
        } else {
            parent.setRightChild(newNode);
        }
        newNode.setParent(parent);

        recolorAndRotate(newNode);

        return this;
    }

    private void recolorAndRotate(Node<T> newNode){
        Node<T> parent = newNode.getParent();

        if (newNode != root && !parent.getColor()){
            Node<T> grandparent = newNode.getParent().getParent();
            Node<T> parentSibling = parent.isLeftChild()? grandparent.getRightChild():grandparent.getLeftChild();

            if(parentSibling != null && !parentSibling.getColor()){ //parentsibling is red
                Recoloring(parent,parentSibling,grandparent);
            }
            else if(parent.isLeftChild()){//parent sibling is black and parent is left child
                handle_LLandLR(newNode,parent,grandparent);
            }
            else if(!parent.isLeftChild()){ //parent sibling is black and parent is right child
                handle_RRandRL(newNode,parent,grandparent);
            }
        }
        root.setColor(true);
    }

    private void Recoloring(Node<T> parent,Node<T> parentSibling,Node<T> grandparent){

        parent.flipColor();
        parentSibling.flipColor();
        grandparent.flipColor();
        recolorAndRotate(grandparent);
    }

    private void handle_LLandLR(Node<T> newNode,Node<T> parent,Node<T> grandparent){
        
        if(!newNode.isLeftChild())rotateLeft(parent); //in case of LR

        parent.flipColor();
        grandparent.flipColor();
        rotateRight(grandparent);
        //if(newNode.getParent() != null)recolorAndRotate(newNode.isLeftChild()? parent:grandparent);
    }

    private void handle_RRandRL(Node<T> newNode,Node<T> parent,Node<T> grandparent){
        
        if(newNode.isLeftChild())rotateRight(parent);//in case of RL

        parent.flipColor();
        grandparent.flipColor();
        rotateLeft(grandparent);
        //if(newNode.getParent() != null)recolorAndRotate(newNode.isLeftChild()? grandparent:parent);
    }

    private void rotateRight(Node<T> node){

        Node<T> leftNode = node.getLeftChild();
        node.setLeftChild(leftNode.getRightChild());
        if(node.getLeftChild() != null){
            node.getLeftChild().setParent(node);
        }
        leftNode.setRightChild(node);
        //leftNode.setParent(node.getParent());
        updateChildrenOfParentNode(node,leftNode);
        node.setParent(leftNode);
    }

    private void rotateLeft(Node<T> node){
        Node<T> rightNode = node.getRightChild();
        node.setRightChild(rightNode.getLeftChild());
        if(node.getRightChild() != null){
            node.getRightChild().setParent(node);
        }
        rightNode.setLeftChild(node);
        // rightNode.setParent(node.getParent());
        updateChildrenOfParentNode(node,rightNode);
        node.setParent(rightNode);
    }

    private void updateChildrenOfParentNode(Node<T> node,Node<T> tempNode){
        if(node.getParent() == null)root = tempNode;
        else if(node.isLeftChild())node.getParent().setLeftChild(tempNode);
        else node.getParent().setRightChild(tempNode);

        if (tempNode != null) {
            tempNode.setParent(node.getParent());
        }
    }

    private Node<T> deleteNodeWithZeroOrOneChild(Node<T> node) {
        // Node has ONLY a left child --> replace by its left child
        if (node.getLeftChild() != null) {
            updateChildrenOfParentNode(node, node.getLeftChild());
            return node.getLeftChild(); // moved-up node
        }

        // Node has ONLY a right child --> replace by its right child
        else if (node.getRightChild() != null) {
            updateChildrenOfParentNode(node, node.getRightChild());
            return node.getRightChild(); // moved-up node
        }
      
        // Node has no children -->
        // * node is red --> just remove it
        // * node is black --> replace it by a temporary NIL node (needed to fix the R-B rules)
        else {
          Node<T> newChild = node.getColor() == true ? new NilNode() : null;
          updateChildrenOfParentNode(node, newChild);
          return newChild;
        }
    }

    private Node<T> findMinimum(Node<T> node) {
        while (node.getLeftChild() != null) {
          node = node.getLeftChild();
        }
        return node;
    }

    @Override
    public void delete(T data) {
        
        Node<T> node = root;
        // Find the node to be deleted
        while (node != null && data.compareTo((T) node.getData()) != 0) {
            if (data.compareTo((T) node.getData()) < 0)node = node.getLeftChild();
            else node = node.getRightChild(); 
        }

        // Node not found
        if (node == null) return;

        Node<T> movedUpNode; // node to start fix from
        boolean deletedNodeColor;

        // Node has zero or one child
        if (node.getLeftChild() == null || node.getRightChild() == null) {
            movedUpNode = deleteNodeWithZeroOrOneChild(node);
            deletedNodeColor = node.getColor();
        }
        else{ // Node has two children
            
            Node<T> inOrderSuccessor = findMinimum(node.getRightChild());// Find minimum node of right subtree
            node.setData(inOrderSuccessor.getData());
            movedUpNode = deleteNodeWithZeroOrOneChild(inOrderSuccessor);// Delete inorder successor
            deletedNodeColor = inOrderSuccessor.getColor();
        }

        if (deletedNodeColor == true) {//deleted node is Black
            fixRedBlackPropertiesAfterDelete(movedUpNode);

            //Remove the temporary NIL node
            if (movedUpNode.getClass() == NilNode.class) {
                updateChildrenOfParentNode(movedUpNode, null);
            }
        }
    }

    private void fixRedBlackPropertiesAfterDelete(Node<T> node){
        if (node == root) {
            node.setColor(true);
            return;
        }

        Node<T> sibling = node.getSibling();

        //sibling is red
        if (!sibling.getColor()){
            handleRedSibling(node, sibling);
            sibling = node.getSibling(); // Get new sibling
        }

        //Black sibling with two black children
        if (isBlack(sibling.getLeftChild()) && isBlack(sibling.getRightChild())){
            sibling.setColor(false); //Make sibiling Red
        
            //Black sibling with two black children + RED parent
            if (!node.getParent().getColor()){
                node.getParent().setColor(true);//make parent black 
            } 
            else{//Black sibling with two black children + BLACK parent
                
              fixRedBlackPropertiesAfterDelete(node.getParent());//reapply Cases
            }
        }
        else { //Black sibling with at least one red child
            handleBlackSiblingWithAtLeastOneRedChild(node, sibling);
        }
    }

    private void handleRedSibling(Node<T> node,Node<T> sibling) {
        // Recolor...
        sibling.flipColor();
        node.getParent().flipColor();
    
        // ... and rotate
        if (node.isLeftChild()) {
          rotateLeft(node.getParent());
        } else {
          rotateRight(node.getParent());
        }
    }

    private void handleBlackSiblingWithAtLeastOneRedChild(Node<T> node, Node<T> sibling){
        //Black sibling with near red nephew
        if(node.isLeftChild() && isBlack(sibling.getRightChild())){
            sibling.getLeftChild().flipColor();
            sibling.flipColor();

            rotateRight(sibling);//rotate in opposite direction of DB
            sibling = node.getSibling();
        }else if(!node.isLeftChild() && isBlack(sibling.getLeftChild())){
            sibling.getLeftChild().flipColor();
            sibling.flipColor();

            rotateLeft(sibling);//rotate in opposite direction of DB
            sibling = node.getSibling();
        }

        sibling.setColor(node.getParent().getColor());
        node.getParent().setColor(true);

        if(node.isLeftChild()){
            sibling.getRightChild().setColor(true); //change red child to black
            rotateLeft(node.getParent());
        }
        else{
            sibling.getLeftChild().setColor(true); //change red child to black
            rotateRight(node.getParent());
        }

    }

    private boolean isBlack(Node<T> node) {
        return node == null || node.getColor();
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
