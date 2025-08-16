package soal3;

public class MainApp {
    public static void run() {
        int[] angka = {43, 5, 9, 42, 6, 11, 41, 7, 13, 100, 12, 70, 24, 40, 36};
        DoublyLinkedList dll = new DoublyLinkedList();

        System.out.println("a. Insert semua angka ke Doubly Linked List dan tampilkan:");
        for (int n : angka) {
            dll.insert(n);
        }
        System.out.print("Linked List: ");
        dll.printList();
        System.out.println();

        System.out.println("b. Insert angka 15 setelah angka 12:");
        dll.insertAfter(12, 15);
        System.out.print("Linked List: ");
        dll.printList();
        System.out.println();

        System.out.println("c. Delete angka 41:");
        dll.delete(41);
        System.out.print("Linked List: ");
        dll.printList();
        System.out.println();
    }
}

