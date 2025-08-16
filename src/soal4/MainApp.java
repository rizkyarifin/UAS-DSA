package soal4;

public class MainApp {
    public static void run() {
        int[] data = {22, 17, 12, 19, 27, 9, 25, 20, 21, 27};
        BinarySearchTree bst = new BinarySearchTree();
        System.out.println("a. Insert elemen ke Binary Search Tree:");
        for (int n : data) {
            System.out.print("Insert " + n + ": ");
            bst.insert(n);
            bst.printInOrder();
        }
        System.out.println();
        System.out.println("b. Traversal hasil akhir BST:");
        System.out.print("Inorder   : ");
        bst.printInOrder();
        System.out.print("Preorder  : ");
        bst.printPreOrder();
        System.out.print("Postorder : ");
        bst.printPostOrder();
        System.out.println();
    }
}

