package soal1;

import java.util.*;

public class MainApp {
    public static void run() {
        List<Transportation> daftarTransportasi = new ArrayList<>();

        Transportation busEkonomi = new Bus("Bus Ekonomi", 40);
        System.out.println("Bus Ekonomi ditambahkan ke sistem.");
        daftarTransportasi.add(busEkonomi);

        Transportation keretaCepat = new Train("Kereta Cepat", 10, 50);
        System.out.println("Kereta Cepat ditambahkan ke sistem.");
        daftarTransportasi.add(keretaCepat);

        Transportation busVIP = new Bus("Bus VIP", 30);
        System.out.println("Bus VIP ditambahkan ke sistem.");
        daftarTransportasi.add(busVIP);

        System.out.println();
        System.out.println("Daftar Transportasi:");
        int totalKapasitas = 0;
        for (Transportation t : daftarTransportasi) {
            System.out.printf("Nama Transportasi: %s, Kapasitas: %d penumpang\n", t.getName(), t.getCapacity());
            totalKapasitas += t.getCapacity();
        }
        System.out.println();
        System.out.printf("Total Kapasitas Semua Transportasi: %d penumpang\n", totalKapasitas);
        System.out.println();
    }
}

