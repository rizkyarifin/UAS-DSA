package soal5;

public class HashTable {
    private String[] table;
    private int size;

    public HashTable(int size) {
        this.size = size;
        table = new String[size];
    }

    // Hash function sederhana (sum karakter mod size)
    private int hash(String key) {
        int hash = 0;
        for (char c : key.toCharArray()) {
            hash += c;
        }
        return hash % size;
    }

    // Insert dengan Linear Probing
    public void insert(String key) {
        int idx = hash(key);
        int startIdx = idx;
        while (table[idx] != null) {
            idx = (idx + 1) % size;
            if (idx == startIdx) {
                System.out.println("Tabel penuh, tidak bisa insert: " + key);
                return;
            }
        }
        table[idx] = key;
        System.out.println("Insert '" + key + "' di index " + idx);
    }

    // Print isi tabel
    public void printTable() {
        System.out.println("Hash Table:");
        for (int i = 0; i < size; i++) {
            System.out.println(i + ": " + (table[i] != null ? table[i] : "-") );
        }
    }
}

