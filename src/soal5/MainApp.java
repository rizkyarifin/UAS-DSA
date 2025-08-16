package soal5;

public class MainApp {
    public static void run() {
        String[] data = {"Motor", "Mobil", "Bus", "Truk", "Kereta", "Sepeda", "Kapal"};
        HashTable ht = new HashTable(7);
        System.out.println("a. Insert data ke Hash Table (Linear Probing jika collision):");
        for (String s : data) {
            ht.insert(s);
        }
        System.out.println();
        ht.printTable();
        System.out.println();
    }
}

