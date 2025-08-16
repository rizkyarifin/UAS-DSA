package soal2;

public class SingleLinkedList {
    private Node head;

    public SingleLinkedList() {
        head = null;
    }

    // Insert di akhir
    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    // Insert setelah value tertentu
    public void insertAfter(int after, int data) {
        Node current = head;
        while (current != null) {
            if (current.data == after) {
                Node newNode = new Node(data);
                newNode.next = current.next;
                current.next = newNode;
                return;
            }
            current = current.next;
        }
    }

    // Delete node dengan value tertentu
    public void delete(int data) {
        if (head == null) return;
        if (head.data == data) {
            head = head.next;
            return;
        }
        Node current = head;
        while (current.next != null) {
            if (current.next.data == data) {
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }
    }

    // Tampilkan isi linked list
    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) System.out.print(", ");
            current = current.next;
        }
        System.out.println();
    }

    // Langkah-langkah sesuai soal
    public void runSoal() {
        int[] angka = {43, 5, 9, 42, 6, 40, 36, 16, 35, 14, 30, 25, 11, 41, 7, 13, 100, 12, 70, 24};
        System.out.println("a. Insert semua angka ke Single Linked List dan tampilkan:");
        for (int n : angka) {
            insert(n);
        }
        System.out.print("Linked List: ");
        printList();
        System.out.println();

        System.out.println("b. Insert angka 66 setelah angka 16:");
        insertAfter(16, 66);
        System.out.print("Linked List: ");
        printList();
        System.out.println();

        System.out.println("c. Delete angka 100:");
        delete(100);
        System.out.print("Linked List: ");
        printList();
        System.out.println();
    }
}
