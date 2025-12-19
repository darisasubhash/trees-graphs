//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        BinarySearchTree<Integer> tree=new BinarySearchTree<>();
        tree.insert(20);
        tree.insert(40);
        tree.insert(25);
        tree.insert(26);
        tree.insert(35);
        tree.insert(90);
        tree.insert(65);
        tree.insert(82);

        System.out.print("Inorder: ");
        tree.inorder();

        System.out.print("Preorder: ");
        tree.preorder();

        System.out.print("Postorder: ");
        tree.postorder();

        System.out.println("Search 40: " + tree.search(40));
        System.out.println("Search 100: " + tree.search(100));
        System.out.println("Search 30: " + tree.search(30));


    }
}