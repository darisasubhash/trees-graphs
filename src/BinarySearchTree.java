import java.util.LinkedList;
import java.util.Queue;

public class BinarySearchTree<T extends Comparable<T>>{
 private Node<T> root;
    public void insert(T value) {
        root = insertNode(root, value);
    }

    private Node<T> insertNode(Node<T> current, T value) {
        if (current == null) {
            return new Node<>(value);
        }
        if(value.compareTo(current.getData())<0){
            current.setLeft(insertNode(current.getLeft(),value));
        }
        else if (value.compareTo(current.getData())>0){
            current.setRight(insertNode(current.getRight(),value));
        }

        return current;
    }
    public boolean search(T value){
        return searchNode(root,value);
    }

    private boolean searchNode(Node<T> current, T value) {
        if(current==null){
            return false;
        }
        if (value.compareTo(current.getData()) == 0){
            return true;
        }
        if (value.compareTo(current.getData())<0){
            return searchNode(current.getLeft(),value);
        }
        else if(value.compareTo(current.getData())>0){
            return searchNode(current.getRight(),value);
        }

        return false;
    }

    public void delete(T value){
        root=deleteNode(root,value);
    }

    private Node<T> deleteNode(Node<T> current, T value) {
        if (current == null) {
            return null;
        }
        int comparedvalue= value.compareTo(current.getData());
        if(comparedvalue<0){
            current.setLeft(deleteNode(current.getLeft(),value));
        }
        else if(comparedvalue>0){
            current.setRight(deleteNode(current.getRight(),value));
        }
        else{
            if(current.getLeft()==null && current.getRight()==null){
                return null;
            }
            if(current.getLeft()==null){
                return current.getRight();
            }
            if(current.getRight()==null){
                return current.getLeft();
            }
            T minimumvalue = findMinimmValue(current.getRight());
            current.setData(minimumvalue);
            current.setRight(deleteNode(current.getRight(),minimumvalue));
        }

        return current;
    }

    private T findMinimmValue(Node<T> node) {
        while(node.getLeft()!=null){
            node=node.getLeft();
        }
        return node.getData();
    }

    public void inorder(){
        inorderNode(root);
        System.out.println();
    }

    private void inorderNode(Node<T> node) {
        if(node!=null){
            inorderNode(node.getLeft());
            System.out.println(node.getData()+" ");
            inorderNode(node.getRight());
        }
    }
    public void preorder(){
        preorderNode(root);
        System.out.println();
    }

    private void preorderNode(Node<T> node) {
        if(node!=null){
            System.out.println(node.getData()+" ");
            preorderNode(node.getLeft());
            preorderNode(node.getRight());
        }
    }

    public void postorder(){
        postorderNode(root);
        System.out.println();
    }

    private void postorderNode(Node<T> node) {
        if(node!=null){
            postorderNode(node.getLeft());
            postorderNode(node.getRight());
            System.out.println(node.getData()+" ");
        }
    }


}

