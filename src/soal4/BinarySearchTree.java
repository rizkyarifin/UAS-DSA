package soal4;

// Kelas BinarySearchTree untuk implementasi BST
public class BinarySearchTree {
    // Root dari BST
    private Node root;

    // Konstruktor
    public BinarySearchTree() {
        root = null;
    }

    // Method untuk insert data ke BST
    public void insert(int data) {
        root = insertRec(root, data);
    }

    // Rekursif insert node ke BST
    private Node insertRec(Node node, int data) {
        // Jika node kosong, buat node baru
        if (node == null) {
            return new Node(data);
        }
        // Jika data lebih kecil, insert ke kiri
        if (data < node.data) {
            node.left = insertRec(node.left, data);
        } else { // Jika data lebih besar/sama, insert ke kanan
            node.right = insertRec(node.right, data);
        }
        return node;
    }

    // Traversal inorder (kiri, root, kanan)
    public void printInOrder() {
        printInOrderRec(root);
        System.out.println();
    }

    // Rekursif inorder traversal
    private void printInOrderRec(Node node) {
        if (node != null) {
            printInOrderRec(node.left);
            System.out.print(node.data + " ");
            printInOrderRec(node.right);
        }
    }

    // Traversal preorder (root, kiri, kanan)
    public void printPreOrder() {
        printPreOrderRec(root);
        System.out.println();
    }

    // Rekursif preorder traversal
    private void printPreOrderRec(Node node) {
        if (node != null) {
            System.out.print(node.data + " ");
            printPreOrderRec(node.left);
            printPreOrderRec(node.right);
        }
    }

    // Traversal postorder (kiri, kanan, root)
    public void printPostOrder() {
        printPostOrderRec(root);
        System.out.println();
    }

    // Rekursif postorder traversal
    private void printPostOrderRec(Node node) {
        if (node != null) {
            printPostOrderRec(node.left);
            printPostOrderRec(node.right);
            System.out.print(node.data + " ");
        }
    }
}
