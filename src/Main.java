//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import soal1.*;
import soal2.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("=== MENU UAS Data Structure & Algorithm ===");
            System.out.println("1. Soal 1 - Sistem Pemesanan Tiket Transportasi");
            System.out.println("2. Soal 2 - Single Linked List");
            System.out.println("3. Soal 3 - Doubly Linked List");
            System.out.println("4. Soal 4 - Binary Search Tree");
            System.out.println("5. Soal 5 - Hash Table (Linear Probing)");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // consume newline
            System.out.println();
            switch (pilihan) {
                case 1:
                    soal1Menu();
                    break;
                case 2:
                    soal2Menu();
                    break;
                case 3:
                    soal3Menu();
                    break;
                case 4:
                    soal4Menu();
                    break;
                case 5:
                    soal5Menu();
                    break;
                case 0:
                    System.out.println("Terima kasih!");
                    return;
                default:
                    System.out.println("Menu tidak valid. Silakan pilih lagi.\n");
            }
        }
    }

    // Menu untuk soal 1
    public static void soal1Menu() {
        soal1.MainApp.run();
    }

    // Menu untuk soal 2
    public static void soal2Menu() {
        soal2.MainApp.run();
    }

    // Menu untuk soal 3
    public static void soal3Menu() {
        soal3.MainApp.run();
    }

    // Menu untuk soal 4
    public static void soal4Menu() {
        soal4.MainApp.run();
    }

    // Menu untuk soal 5
    public static void soal5Menu() {
        soal5.MainApp.run();
    }
}