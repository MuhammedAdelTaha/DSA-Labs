public class AVL_Tree<T extends Comparable<T>> implements IBinarySearchTree<T> {
    
    private class AVL_Node {
        private T data;
        private int height = 1;
        private AVL_Node parent = null; 
        private AVL_Node left = null; 
        private AVL_Node right = null;
    
        AVL_Node(T data) {
            this.data = data;
        }
    }

    private AVL_Node root;
    private int size;

    @Override
    public boolean insert(T element) {
        if (search(element))
            return false;

        insert(element, root);
        return true;
    }

    @Override
    public boolean delete(T element) {
        if (!search(element))
            return false;
        delete(element, root);
        if (size == 0)
            root = null;
        return true;
    }

    @Override
    public boolean search(T element) {
        return search(element, root);
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public int height() {
        return root.height;
    }

    private void insert(T element, AVL_Node root) {
        if (size == 0) {
            AVL_Node newNode = new AVL_Node(element);
            this.root = newNode;
            size++;
            return;
        }
        
        if (element.compareTo(root.data) > 0) {
            if (root.right == null) {
                AVL_Node newNode = new AVL_Node(element);
                root.right = newNode;
                newNode.parent = root;
                size++;
            }
            else {
                insert(element, root.right);
            }
        }
        else if (element.compareTo(root.data) < 0) {
            if (root.left == null) {
                AVL_Node newNode = new AVL_Node(element);
                root.left = newNode;
                newNode.parent = root;
                size++;
            }
            else {
                insert(element, root.left);
            }

        }
        updateNode(root);
    }

    private AVL_Node delete(T element, AVL_Node root) {
        if (element.compareTo(root.data) > 0) {
            root.right =  delete(element, root.right);
        }
        else if (element.compareTo(root.data) < 0) {
            root.left = delete(element, root.left);
        }
        else {
            AVL_Node replacementNode;
            if (root.right != null) {
                replacementNode = root.right;
                while (replacementNode.left != null)
                    replacementNode = replacementNode.left;

                root.data = replacementNode.data;
                root.right = delete(root.data, root.right);
            }
            else if (root.left != null) {
                replacementNode = root.left;
                while (replacementNode.right != null)
                    replacementNode = replacementNode.right;

                root.data = replacementNode.data;
                root.left = delete(root.data, root.left);
            }
            else if (root.right == null && root.left == null) {
                size--;
                return null;
            }
        }
        updateNode(root);
        return root;
    }

    private boolean search(T element, AVL_Node root) {
        if (size == 0)
            return false;
        
        if (element.compareTo(root.data) > 0) {
            if (root.right == null)
                return false;

            return search(element, root.right);
        }
        else if (element.compareTo(root.data) < 0) {
            if (root.left == null)
                return false;

            return search(element, root.left);
        }

        return true;
    }

    private void updateNode(AVL_Node node) {
        int height = 0;
        if (node.right != null)
            height = Math.max(height, node.right.height);
        if (node.left != null)
            height = Math.max(height, node.left.height);

        node.height = height + 1;

        int rightHeight = node.right != null ? node.right.height : 0;
        int leftHeight = node.left != null ? node.left.height : 0;

        if (rightHeight > leftHeight + 1) {
            if (node.right.right != null) { // right right
                leftRotate(node);
            }
            else if (node.right.left != null) { // right left
                rightRotate(node.right);
                leftRotate(node);
            }
        }

        if (leftHeight > rightHeight + 1) {
            if (node.left.left != null) { // left left
                rightRotate(node);
            }
            else if (node.left.right != null) { // left right
                leftRotate(node.left);
                rightRotate(node);
            }
        }
    }

    private void rightRotate(AVL_Node node) {
        AVL_Node child = node.left;

        node.left = child.right;
        if (child.right != null)
            child.right.parent = node;
        
        child.parent = node.parent;
        if (node != root) {
            if (node == node.parent.left)
                child.parent.left = child;
            else
                child.parent.right = child;
        }

        child.right = node;
        node.parent = child;

        if (node == root) {
            root = child;
            root.parent = null;
        }

        updateNode(node);
        updateNode(child);
    }

    private void leftRotate(AVL_Node node) {
        AVL_Node child = node.right;

        node.right = child.left;
        if (child.left != null)
            child.left.parent = node;
        
        child.parent = node.parent;
        if (node != root) {
            if (node == node.parent.left)
                child.parent.left = child;
            else
                child.parent.right = child;
        }
        
        child.left = node;
        node.parent = child;

        if (node == root) {
            root = child;
            root.parent = null;
        }

        updateNode(node);
        updateNode(child);
    }
}
